## 2400_Final_Project Bank Management System by Katelyn and Margaret
## Report ##
The repository README should list each member’s responsibilities, 
and docs/CONTRIBUTIONS.md should summarize commits, features, tests, and documentation completed by each member.
```diff
-Phase 2: Model the data
    Define the record types and relationships. Choose an initial data structure for each operation. Draw a small diagram and include it in docs/DESIGN.md.
-Phase 4: Test and analyze
    Write tests before the final demo. Include empty input, one-element input, duplicate values, invalid values, and a realistic multi-record case when applicable. Complete docs/COMPLEXITY.md using variables that describe the input size.
-Phase 5: Package and communicate
    Update the README, add sample data, record a demo, review the clean-clone instructions, and complete the submission checklist.

demo:Acceptance examples

A transfer of 25.00 from an account with 100.00 leaves 75.00 and credits the recipient 25.00.
A failed transfer leaves both balances and the transaction history unchanged.
Batch results preserve input order even if some transactions fail.
Loading a saved simulation reproduces balances and transaction histories.

+Demo: Unsuccessful Versus Successful Transfer
    Inputs: 
    1
    LeonKennedy
    600
    3
    LeonKennedy1
    400
    1
    6
    1
    Chris Redfield
    400
    1
    3
    LeonKennedy1
    100
    1
    5
    5
    1
+Demo: Withdrawls and Deposit
    2 successful withdrawls and one deposit. 1 unsuccessful withdrawl
    Inputs:
    1
    Steve Rogers
    200
    1
    10
    1
    1
    20
    1
    2
    10
    1
    1
    500
    1
    5
    5
    1