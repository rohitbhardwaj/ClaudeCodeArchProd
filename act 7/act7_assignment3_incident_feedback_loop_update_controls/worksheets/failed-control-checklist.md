# Failed-Control Checklist

```text
[ ] CLAUDE.md clearly prohibits customerEmail in logs
[ ] PR template asks whether logging changed
[ ] PR template asks whether PII was added
[ ] CODEOWNERS routes logging changes to security/SRE
[ ] CI scans for forbidden PII fields
[ ] Tests assert forbidden fields are not logged
[ ] Reviewer checklist includes privacy/logging review
[ ] Training includes logging-risk kata
[ ] Metrics track PII findings
[ ] Incident review updates controls
```

## Final Question

```text
Did the incident produce control updates, or only a code fix?
```
