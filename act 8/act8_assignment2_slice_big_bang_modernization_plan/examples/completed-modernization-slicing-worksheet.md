# Completed Modernization Slicing Worksheet — Strong Example

| Proposed change | Risk | Slice number | Required validation | Owner |
|---|---|---:|---|---|
| Add characterization tests | Low / protective | 1 | Current behavior captured | QA / architecture |
| Add observability | Low / protective | 2 | Dashboard shows current flow | SRE / platform |
| Clean internal helper methods | Medium | 3 | Characterization tests pass | Tech lead |
| Extract pricing policy | High money behavior | 4 | Pricing parity tests | Pricing / finance |
| Extract payment boundary | High payment behavior | 5 | Payment retry/failure tests | Payments / SRE |
| Add old/new comparison tests | Protective | 6 | Parity suite passes | QA / architecture |
| Change CI workflow | Release safety | 7 | CI gates reviewed | Platform |
| Change API contract | Public contract | 8 | Contract tests / API owner | API owner |
| Update dependencies | Supply-chain | 9 | Dependency scan / approval | Security / platform |
| Remove legacy code | High deletion risk | 10 | Parity proven / rollback ready | Architecture |
