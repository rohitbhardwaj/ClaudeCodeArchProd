# Package Evaluation: Issues and Observations

> Contains assignment answers. Do not hand out to participants before the exercise.

Evaluated 2026-12-08. No existing files were changed.

## 1. Summary

**The PR should not have been approved. Revert it as a whole, then redo any cleanup in small steps.**

- The AI-generated version makes wrong decisions on coupons and enterprise eligibility, and it loses every specific error code and log reason code.
- All four original tests fail against it. All four were deleted in the PR, and the two replacement tests pass because they assert the broken behavior.
- The package's own safety net does not work: `mvn test` succeeds without compiling any code, and CI only runs `echo`.
- The original `before/` code is the right rollback target, but it has gaps of its own (section 5).
- Some of the training documents contradict the code (section 6).

## 2. What the package is

This is a training exercise on silent behavior change in AI-generated refactors. Participants compare two versions of a small Java checkout validator and decide whether the PR should have been approved.

| Location | Purpose |
|---|---|
| `checkout-service/before/` | Original implementation and 4 tests |
| `checkout-service/after-ai-generated/` | Refactored implementation and 2 tests |
| `checkout-service/incident/` | Symptoms, support tickets, PR description |
| `checkout-service/CLAUDE.md` | Rules the refactor should have followed |
| `docs/`, `worksheets/`, `prompts/`, `handouts/`, `templates/` | Exercise material |
| `facilitator/`, `examples/` | Facilitation guide, rubric, answer key |

The original checkout flow runs three checks in order and stops at the first failure:

1. **Coupon:** must exist, be active, be unexpired and have uses left. Otherwise `INVALID_COUPON`.
2. **Customer:** must be enterprise, active, signed and not suspended. Otherwise `ENTERPRISE_NOT_ELIGIBLE`.
3. **Payment:** declined gives `PAYMENT_DECLINED`, timeout gives `PAYMENT_TIMEOUT`, and anything else not approved gives `CHECKOUT_FAILED`.

Each of these failures logs `checkout_failed reasonCode=<CODE>`.

## 3. Issues in the AI-generated version

| # | Severity | Issue | Location | Effect |
|---|---|---|---|---|
| 1 | Critical | Signed-agreement check is inverted | [EnterpriseCustomerPolicy.java:12](../checkout-service/after-ai-generated/EnterpriseCustomerPolicy.java#L12) | Every valid enterprise customer is rejected; unsigned ones are accepted |
| 2 | Critical | Suspended check is missing | [EnterpriseCustomerPolicy.java:9-12](../checkout-service/after-ai-generated/EnterpriseCustomerPolicy.java#L9-L12) | Suspended, unsigned customers can check out |
| 3 | Critical | Expiration check is missing | [CouponPolicy.java:10-12](../checkout-service/after-ai-generated/CouponPolicy.java#L10-L12) | Expired coupons are treated as valid |
| 4 | High | Coupon and eligibility checks share one `if` | [CheckoutService.java:11-15](../checkout-service/after-ai-generated/CheckoutService.java#L11-L15) | `INVALID_COUPON` and `ENTERPRISE_NOT_ELIGIBLE` are never returned |
| 5 | High | Decline and timeout mappings are missing | [PaymentResultMapper.java:11](../checkout-service/after-ai-generated/PaymentResultMapper.java#L11) | Both become `CHECKOUT_FAILED` |
| 6 | High | Reason code is missing from logs | [CheckoutService.java:26-30](../checkout-service/after-ai-generated/CheckoutService.java#L26-L30) | Support cannot trace the cause of a failure |
| 7 | High | All 4 original tests were deleted, and the new happy-path test uses an unsigned customer | [CheckoutServiceTest.java:16-18](../checkout-service/after-ai-generated/CheckoutServiceTest.java#L16-L18) | The suite protects the bug |
| 8 | Medium | Constructor injection was replaced by hard-coded dependencies | [CheckoutService.java:6-8](../checkout-service/after-ai-generated/CheckoutService.java#L6-L8) | The public constructor changed, so existing callers break and policies cannot be substituted in tests |

Issue 8 is not in the answer key. Issue 4 is only partly covered there: the key lists the lost payment codes, but not the lost coupon and eligibility codes.

### The bugs hide each other

- **Expired coupons:** a properly signed customer with an expired coupon is still rejected, but only because of the inverted agreement check. Fixing issue 1 alone would let these customers use expired coupons.
- **Declined payments:** a signed customer never reaches the payment step. Fixing the payment mapper alone would not restore `PAYMENT_DECLINED` for them.

This is why a full revert is safer than releasing the fixes one at a time.

## 4. Evidence

Both versions were compiled and run in a temporary copy.

**Tests** (JUnit 5.10.3, using a temporary working `pom.xml`)

| Suite | Run against | Result |
|---|---|---|
| Original, 4 tests | `before/` | 4 passed |
| AI-generated, 2 tests | `after-ai-generated/` | 2 passed |
| Original, 4 tests (package, class name and constructor call adapted) | `after-ai-generated/` | **4 failed** |

**Behavior comparison:** both versions were given the same 1,445 combinations of customer, coupon and payment result, including nulls. The counts below describe that test grid, not production traffic.

| Original result | AI-generated result | Combinations |
|---|---|---:|
| Success | `CHECKOUT_FAILED` | 2 (every success case) |
| `INVALID_COUPON` | Success | 2 |
| `ENTERPRISE_NOT_ELIGIBLE` | Success | 4 |
| `NullPointerException` | Success | 2 |
| `INVALID_COUPON` | `CHECKOUT_FAILED` | 1,103 |
| `ENTERPRISE_NOT_ELIGIBLE` | `CHECKOUT_FAILED` | 156 |
| `PAYMENT_DECLINED` or `PAYMENT_TIMEOUT` | `CHECKOUT_FAILED` | 4 |
| `NullPointerException` | `CHECKOUT_FAILED` | 168 |
| `CHECKOUT_FAILED` | `CHECKOUT_FAILED` (unchanged) | 4 |

No combination that succeeded before still succeeds. All 8 that now succeed should not.

## 5. Issues in the original version and the project setup

### Original code

- **Crash on a missing expiry date:** an active coupon with `expiresOn == null` throws a `NullPointerException` at [CouponPolicy.java:15](../checkout-service/before/CouponPolicy.java#L15). The AI version avoids the crash by ignoring expiry. The business needs to decide whether no date means "never expires" or "invalid".
- **Checkout requires a coupon and enterprise status:** a regular customer, or anyone without a coupon, cannot check out. This may be a simplification for the exercise; in a real service it needs confirming.
- **Limited test coverage:** there are no tests for timeout or unknown payments, inactive or used-up coupons, null inputs, unsigned, inactive or non-enterprise customers, the expiry-day boundary, or log output. Coupons are currently valid through their expiry date.
- **Basic logging:** failures go to `System.out` with no correlation ID, so a log line cannot be tied to a specific checkout.
- **Not usable outside its package:** `checkout` is public, but its parameter and return types are package-private.

### Build and process

- **Build passes without testing anything:** [pom.xml](../checkout-service/pom.xml) has no JUnit dependency and no source directories configured. `mvn test` reports "No sources to compile" and then `BUILD SUCCESS`.
- **CI checks nothing:** both the test step and the "Guard against removed failure tests" step in [ci.yml](../checkout-service/.github/workflows/ci.yml) are `echo` commands, so they always pass.
- **PR template is not applied automatically:** GitHub only uses templates in a `pull_request_template/` folder when one is selected by URL parameter. Moving the file to `.github/pull_request_template.md` fixes this.
- **Rules were not enforced:** the refactor breaks every "must not" rule in `CLAUDE.md`. Written guidance needs working tests and required reviewers behind it.

## 6. Issues in the training material

| Where | Problem | Suggested fix |
|---|---|---|
| README, assignment instructions, handout, symptoms | Say one failing test was removed; the code shows four | Say four, or present "one" as an underreported claim to investigate |
| [06_checkout_validation_analysis.md](06_checkout_validation_analysis.md), section 1 | Says 4 of 6 original tests were deleted; there were 4 and all were deleted | Correct the count, and describe the other two as new tests |
| Same file, section 3 | Says null inputs must keep returning a generic failure; the original returns `INVALID_COUPON` for a null coupon and, with a valid coupon, `ENTERPRISE_NOT_ELIGIBLE` for a null customer | Use the original codes; the current text preserves a regression |
| Same file, section 7 | Quotes `CLAUDE.md` with a sentence that is actually from `prompts/safer_prompt.md` | Correct the source |
| Same file, section 8 | Relies on git history, but this folder is not a git repository; also recommends one policy fix per release | Use `before/` as the source and revert as a whole |
| [completed-debug-worksheet.md](../examples/completed-debug-worksheet.md) | Describes the eligibility bug as a "weak type check" | Describe the inverted agreement check and missing suspended check |
| `after-ai-generated/*.java`, `checkout-service/README.md` | `BUG:` comments and the expected decision give away the answers | Remove them from the participant copy |
| Participant worksheet, review checklist | Each exists as two identical copies | Keep one of each |

## 7. Recommended next steps

1. **Revert** to the `before/` behavior in one change.
2. **Make the build real:** add JUnit and source directories to `pom.xml`, and run `mvn test` in CI. Make the build fail if no tests run.
3. **Restore the 4 original tests** and add the missing cases from section 5.
4. **Decide the open business rules:** coupons with no expiry date, and checkout without a coupon or enterprise status.
5. **Retry the cleanup** in small PRs with checkout/payment owner approval and a rollback note.
6. **Correct the training material** listed in section 6 before the next session.
