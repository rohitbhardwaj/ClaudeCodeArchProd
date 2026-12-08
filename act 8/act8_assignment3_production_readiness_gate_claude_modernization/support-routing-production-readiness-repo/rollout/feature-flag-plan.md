# Feature Flag Plan

Feature flag:

```text
support.routing.newRouter.enabled
```

Rollout stages:

```text
0% internal only
5% selected traffic
25% monitored traffic
50% monitored traffic
100% after parity and support review
```

Disable condition:

```text
routing error alert fires
support escalation spike
reason-code unknown rate exceeds threshold
```
