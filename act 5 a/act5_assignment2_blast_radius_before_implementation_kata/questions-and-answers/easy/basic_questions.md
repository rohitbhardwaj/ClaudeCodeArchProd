# Easy Questions

## Q1. Why is TaxPolicy in the blast radius?

## Answer

It is the source of the tax exemption rule.

## Reasoning

Claude must know where the tax rule should live.

---

## Q2. Why is PricingService included?

## Answer

It calculates checkout totals.

## Reasoning

Tax changes affect the amount the customer pays.

---

## Q3. Why include web and mobile checkout?

## Answer

They are separate checkout paths.

## Reasoning

Both must apply the same tax behavior.

---

## Q4. Why include rollback?

## Answer

The team needs to disable the exemption if the tax rule is wrong.

## Reasoning

Wrong tax calculation can create production and compliance issues.
