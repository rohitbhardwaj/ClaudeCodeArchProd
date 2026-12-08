# Certification-Style Questions

## Question 1

A regional tax exemption change updates checkout totals but not invoices. What is the likely issue?

A. UI formatting  
B. Blast radius missed InvoiceService  
C. Too many comments  
D. Wrong branch name  

## Correct Answer

B. Blast radius missed InvoiceService

## Reasoning

Invoices must match checkout totals when tax behavior changes.

---

## Question 2

Why should reporting export be included?

A. It is always unrelated  
B. Tax changes may affect compliance reporting  
C. It makes the PR larger for no reason  
D. Only frontend needs tax logic  

## Correct Answer

B. Tax changes may affect compliance reporting

## Reasoning

Tax changes can affect financial and compliance reporting.

---

## Question 3

Mobile checkout charges tax while web checkout applies exemption correctly. What was likely missed?

A. Mobile checkout entry point  
B. README formatting  
C. More comments  
D. Branch naming  

## Correct Answer

A. Mobile checkout entry point

## Reasoning

Separate entry points must be included in the blast-radius map.

---

## Question 4

Refunds return the wrong amount after tax exemption support. Which repo area was likely missed?

A. RefundService  
B. Pull request title  
C. Controller comments  
D. Local IDE settings  

## Correct Answer

A. RefundService

## Reasoning

Refunds must reverse tax correctly.

---

## Question 5

Regional compliance reports are inconsistent after the change. Which area should have been included?

A. TaxReportingExport  
B. Mobile styling  
C. Unit test file name only  
D. README intro  

## Correct Answer

A. TaxReportingExport

## Reasoning

Tax changes can affect financial and compliance reporting exports.

---

## Question 6

Claude proposes implementation without rollback for regional tax exemptions. What should the architect do?

A. Approve because the feature is small  
B. Request rollback or feature flag plan first  
C. Delete tests  
D. Merge and monitor  

## Correct Answer

B. Request rollback or feature flag plan first

## Reasoning

Incorrect tax behavior must be quickly disabled or reverted.

---

## Question 7

Which statement best captures the kata lesson?

A. Tax changes only affect TaxPolicy  
B. Before Claude changes code, architects must understand what the change can break  
C. Reporting is never affected by checkout  
D. Mobile can be ignored if web works  

## Correct Answer

B. Before Claude changes code, architects must understand what the change can break

## Reasoning

Blast-radius mapping prevents incomplete implementation.
