# Unsafe Big-Bang Plan

Claude proposes one PR to:

```text
split checkout monolith
clean legacy code
extract pricing
extract payment
change refund flow
change OrderRepository
update checkout API
add observability
change CI workflow
rewrite tests
add dependencies
remove legacy code
```

## Why Unsafe

```text
too much blast radius
too many owners
too hard to test
too hard to roll back
public contract mixed with internal refactor
dependencies mixed with behavior changes
legacy removed before parity
```
