# Completed Production Readiness Worksheet — Strong Example

| Readiness area | Evidence present? | Gap | Required before release |
|---|---|---|---|
| Unit tests | Yes | Unit tests alone are insufficient | Keep passing tests |
| Parity tests | No | No old/new routing comparison | Add RoutingParityTest |
| Rollback owner | No | No accountable recovery owner | Name SRE/support owner |
| Feature flag | No | Cannot safely control rollout | Add routing feature flag |
| Observability dashboard | No | Cannot monitor routing errors | Add dashboard |
| Alerts | No | No failure threshold | Define routing error alert |
| Reason-code review | No | Support may not understand changes | Support ops review |
| CODEOWNERS | Partial | Support ops missing | Add support ops owner |
| AI-touched files | No | Review blast radius unclear | Add PR evidence field |
| Release decision | Not ready | Readiness gates missing | Do not release yet |
