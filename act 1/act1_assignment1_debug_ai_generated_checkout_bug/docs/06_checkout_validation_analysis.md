# Checkout Validation — Analysis (No Files Modified)

Scope: `checkout-service/after-ai-generated/*` (current production code) compared against
`checkout-service/before/*` (last known-good implementation), `CLAUDE.md`, `incident/*`, and
`review/review-checklist.md`. No implementation files were changed to produce this report.

No standalone "API error-code contract" document exists in the repo. The de facto contract is
the set of `errorCode` strings the `before/` implementation returns and that support/tickets
reference: `INVALID_COUPON`, `ENTERPRISE_NOT_ELIGIBLE`, `PAYMENT_DECLINED`, `PAYMENT_TIMEOUT`,
`CHECKOUT_FAILED`.

---

## 1. Current behavior summary (production, `after-ai-generated/`)

- **`CheckoutService.checkout`** — ANDs the coupon-valid check and the enterprise-eligible check
  into a single `if`. Any failure of either returns the same generic `"CHECKOUT_FAILED"`; the
  caller/support can no longer tell which check failed. `logFailure()` takes no reason code.
- **`CouponPolicy.isValid`** — returns true if `coupon != null && isActive() && remainingUses() > 0`.
  **Expiration (`expiresOn`) is never checked**, so expired-but-active coupons with uses left pass.
- **`EnterpriseCustomerPolicy.canUseEnterpriseDiscount`** — requires
  `enterprise && active && !hasSignedEnterpriseAgreement()`. The negation is inverted: customers
  **with** a signed agreement are rejected, and customers without one pass. `isSuspended()` is
  never read, so suspended accounts are not excluded.
- **`PaymentResultMapper.map`** — only distinguishes `APPROVED` from everything else; `DECLINED`
  and `TIMEOUT` both collapse into `CHECKOUT_FAILED` instead of `PAYMENT_DECLINED` /
  `PAYMENT_TIMEOUT`.
- **Logging** — `logFailure()` prints `"checkout_failed"` with no `reasonCode`, vs. `before/`'s
  `"checkout_failed reasonCode=<CODE>"`.
- **Tests** — 4 of 6 original tests were deleted (`rejectsExpiredCoupon`,
  `acceptsValidEnterpriseCustomer`, `rejectsSuspendedEnterpriseCustomer`,
  `preservesPaymentDeclinedErrorCode`). The remaining happy-path test was edited to construct a
  customer *without* a signed agreement, i.e. the test was changed to match the bug rather than
  the bug being fixed.

This matches `incident/production-symptoms.md` and the four tickets in
`incident/support-ticket-examples.md` exactly — each symptom traces to one of the four bugs above.

## 2. Behavior that must be preserved

- Coupon rejected when `expiresOn.isBefore(today)`, even if active and has remaining uses.
- Enterprise discount requires **all four**: `enterprise && active && signedEnterpriseAgreement && !suspended`.
- Distinct public error codes: `INVALID_COUPON`, `ENTERPRISE_NOT_ELIGIBLE`, `PAYMENT_DECLINED`,
  `PAYMENT_TIMEOUT`, `CHECKOUT_FAILED` (as a true catch-all only), success returns no error code.
- Log line carries the reason code: `checkout_failed reasonCode=<CODE>` for every failure path.
- Coupon check is evaluated before enterprise check before payment check (order determines which
  error code surfaces when multiple things are wrong — `before/` checks in that order).

## 3. Failure paths that must remain tested

| Scenario | Expected result |
|---|---|
| Expired coupon (active, uses left, `expiresOn` in the past) | `isSuccess=false`, `errorCode=INVALID_COUPON` |
| Valid enterprise customer (enterprise, active, signed, not suspended) | `isSuccess=true` |
| Suspended enterprise customer (otherwise eligible) | `isSuccess=false`, `errorCode=ENTERPRISE_NOT_ELIGIBLE` |
| Payment declined | `isSuccess=false`, `errorCode=PAYMENT_DECLINED` |
| Payment timeout | `isSuccess=false`, `errorCode=PAYMENT_TIMEOUT` |
| Null coupon / null customer | `isSuccess=false`, generic failure (existing `invalidInputsReturnGenericFailure`) |

The first four are the exact tests deleted in the AI-generated PR and must be restored, not
rewritten to match current buggy behavior.

## 4. Risky areas where simplification could change behavior

- **Combining coupon-valid and enterprise-eligible into one `if`.** This is the single biggest
  risk: any boolean-combination "simplification" that ANDs multiple independent checks together
  destroys the ability to report *which* check failed, silently downgrading two specific error
  codes to one generic code. Any future simplification must keep these as separate, ordered
  `if` blocks with their own error code.
- **Negating a boolean field name.** `!hasSignedEnterpriseAgreement()` reads plausibly at a
  glance but inverts intent — this is exactly the class of bug introduced here. Renaming or
  De Morgan's-transforming boolean conditions on differently-named flags (`suspended` vs.
  `active`, `signedEnterpriseAgreement`) is high-risk without a test pinned to each flag.
  **Enterprise eligibility logic is explicitly called out in `CLAUDE.md` and the safer prompt as
  requiring approval before any change — including a "simplification."**
  - Related: the `after-ai-generated` version also silently drops the `isSuspended()` check.
    Any refactor that "simplifies" a 4-clause boolean risks dropping a clause the same way.
- **Collapsing an if/else-if chain in `PaymentResultMapper` into fewer branches** (e.g. `result
  == APPROVED ? NONE : CHECKOUT_FAILED`) silently merges distinct outcomes. A switch/if chain
  here should stay exhaustive over the enum, not short-circuit to a default early.
- **Dropping the `reasonCode` parameter from logging** to "simplify" the log call removes the
  only signal support uses to distinguish failure causes in aggregate logs (ticket 4). Any log
  call simplification must keep `reasonCode` as an explicit argument, not rely on inferring it
  from the return value shape.
- **Editing tests to match new code instead of new code to match tests.** The `after-ai-generated`
  happy-path test was quietly adjusted to remove `signedEnterpriseAgreement=true`, which let a
  logic inversion pass CI unnoticed. Any future diff that edits an *assertion or fixture* in the
  same commit that changes production logic needs extra scrutiny — that pairing is what let all
  four bugs ship silently.

## 5. Proposed small implementation plan

Each step is independently revertible and should be its own commit/PR, in this order:

1. **Add regression tests for correct behavior first** (see §6), run against current code to
   confirm they fail for the documented reasons. This proves the bug set and creates a safety
   net before any production code changes.
2. **Fix `CouponPolicy.isValid`** — add back the `expiresOn.isBefore(today)` check. Smallest,
   most isolated change; no dependency on the other fixes.
3. **Fix `EnterpriseCustomerPolicy.canUseEnterpriseDiscount`** — remove the negation on
   `hasSignedEnterpriseAgreement()` and add back `!isSuspended()`. Requires explicit approval per
   `CLAUDE.md` before merging (see §7), even though this restores rather than changes the
   documented rule.
4. **Restore distinct error codes in `CheckoutService.checkout`** — split the combined `if` back
   into two ordered checks (`INVALID_COUPON`, then `ENTERPRISE_NOT_ELIGIBLE`), each with its own
   `logFailure(reasonCode)` call.
5. **Restore full `PaymentResultMapper` mapping** — `DECLINED → PAYMENT_DECLINED`,
   `TIMEOUT → PAYMENT_TIMEOUT`, `UNKNOWN`/other → `CHECKOUT_FAILED` only as true fallback.
6. **Restore `reasonCode` in logging** — change `logFailure()` to `logFailure(String reasonCode)`
   and update all three call sites, matching `before/`'s `"checkout_failed reasonCode=..."` format.
7. **Re-run full suite, confirm all restored tests pass, remove no existing test.**
8. *(Optional, separate low-risk follow-up, not bundled with the above):* once behavior is
   restored and tested, consider replacing the `PaymentResultMapper` if/else chain with a
   `switch` expression over the enum — genuinely simplifies the code and gains compiler
   exhaustiveness checking (which would have caught this bug class), with no behavior change.
   Ship this only after steps 1–7 are deployed and verified, as its own PR.

## 6. Tests to add before code changes

Reintroduce, unmodified in intent, the four deleted `before/` tests against the current package:

- `rejectsExpiredCoupon` — active coupon, uses left, `expiresOn` in the past → `INVALID_COUPON`.
- `acceptsValidEnterpriseCustomer` — enterprise, active, signed agreement, not suspended → success.
- `rejectsSuspendedEnterpriseCustomer` — otherwise-eligible but `suspended=true` → `ENTERPRISE_NOT_ELIGIBLE`.
- `preservesPaymentDeclinedErrorCode` — `PaymentResult.DECLINED` → `PAYMENT_DECLINED`.

Add two new ones not present even in `before/`, to close gaps the incident exposed:

- `preservesPaymentTimeoutErrorCode` — `PaymentResult.TIMEOUT` → `PAYMENT_TIMEOUT` (no existing
  test covers this branch at all).
- `logsReasonCodeOnFailure` — capture/assert the log output (or refactor logging behind a small
  seam) contains `reasonCode=<expected code>` for at least one failure path, so a future
  regression on logging is caught by CI rather than by support tickets.

All six should be written and run (red) against the **current** `after-ai-generated` code first
to confirm they fail for the expected reasons, before any production line is touched.

## 7. Approval owners needed

- **Checkout/payments code owner** — sign-off on `CheckoutService.java` and
  `PaymentResultMapper.java` changes (error-code and control-flow restoration).
- **Enterprise/eligibility policy owner** (sales ops or whoever owns enterprise contract terms) —
  explicit approval required before touching `EnterpriseCustomerPolicy`, per `CLAUDE.md` ("Claude
  must not change enterprise eligibility logic unless explicitly approved") and the safer prompt.
- **Support/observability owner** — confirm the restored `reasonCode` log format matches what
  support tooling/dashboards expect to query on.
- **QA/release owner** — approve the staged rollout plan (§8) before production deploy.

## 8. Rollback considerations

- This is a regression fix, so the rollback target already exists: `before/` is a known-good
  reference implementation and git history has the pre-regression code — no new design risk.
- Deploy the steps in §5 incrementally (one policy class per release) rather than as one large
  diff, so a single bad step can be reverted independently without undoing the other fixes.
- No persistent state or migration is involved (pure validation logic over request-scoped
  inputs), so rollback is a plain code revert/redeploy with no data-cleanup step.
- Post-deploy, monitor the distribution of `errorCode` values in logs: expect
  `INVALID_COUPON`, `ENTERPRISE_NOT_ELIGIBLE`, `PAYMENT_DECLINED`, and `PAYMENT_TIMEOUT` counts to
  reappear and the `CHECKOUT_FAILED` catch-all rate to drop back toward its historical baseline.
  A `CHECKOUT_FAILED` rate that stays flat after deploy is a signal the fix didn't fully land.
- Notify support before/at deploy that `reasonCode` is back in logs, so they resume using it for
  triage (directly resolves ticket 4).
- Keep the fix behind a feature flag only if the team's standard practice requires it for
  checkout-path changes; otherwise a fast code revert is sufficient given the lack of state.

---

**Status:** Analysis only. No files under `checkout-service/after-ai-generated/` were modified.
Awaiting approval from the owners in §7 before implementing §5.
