# Incident Report

## Summary

A Claude-assisted PR added `customerEmail` to production support logs.

## Intended Benefit

Help support debug tickets faster.

## Policy Conflict

Logging policy prohibited customer email in production logs.

## Impact

```text
PII was written to production logs.
Security incident review required.
Logging controls were found incomplete.
```
