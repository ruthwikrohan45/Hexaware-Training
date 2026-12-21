Day 22 – Set 2: Banking Development Team
1. Classification
Activity	Classification	Justification
Explaining an old banking module	Suitable with review	AI can help developers understand existing code and its functionality.
Interpreting banking regulations	Unsuitable without expert review	Incorrect interpretations may result in legal and compliance issues.
Creating unit-test cases	Suitable	AI can suggest test cases for normal inputs, invalid inputs and edge cases.
Uploading customer transaction records	Unsuitable	Customer information may be exposed, creating privacy and security risks.
Summarising technical documents	Suitable	AI can identify important requirements, decisions and project details.
Selecting security algorithms	Unsuitable without review	Incorrect security choices may expose sensitive banking information.
Preparing Git commit messages	Suitable	AI can help write clear messages describing code changes.
Approving loan interest calculations using AI	Unsuitable	Incorrect calculations may affect customers and cause financial losses.
2. Three Suitable Use Cases and Verification

1. Understanding old banking code

   Expected output: Explanation of the module, its functions and how different classes are connected.

   Verification: Compare the explanation with the actual source code and execute relevant tests.

2. Creating unit-test cases

   Expected output: Test cases for valid inputs, invalid inputs and boundary conditions.

   Verification: Run the test cases and check whether the expected results are obtained.

3. Summarising technical documents

   Expected output: A short summary of project requirements, important decisions and dependencies.

   Verification: Cross-check the summary with the original document to avoid missing information.

3. Three Unsuitable Use Cases and Potential Harm

- Interpreting banking regulations: AI may provide incorrect information about banking rules. This can result in compliance problems and legal penalties. Experts should verify regulatory information.

- Uploading customer transaction records: Sharing real customer records can expose personal and financial details. This may lead to data breaches. Developers should use masked or sample data instead.

- Approving loan interest calculations using AI: Incorrect calculations can result in wrong loan amounts or interest charges. All financial calculations must be verified using approved business logic.

4. Five Safe-Use Rules
1. Never share customer details, passwords or confidential banking information with unapproved AI tools.
2. Always review AI-generated code before adding it to the project.
3. Test generated programs properly before using them in real applications.
4. Use sample or masked data instead of actual customer information.
5. Take expert approval for important financial, security and regulatory decisions.
