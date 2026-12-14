# CS 320 Software Test, Automation, and Quality Assurance Portfolio

Draven Chen | SNHU CS 320

## What is in this repository

| Folder | Artifact |
|---|---|
| `Project One - Contact Service/` | `Contact.java`, `ContactService.java`, `ContactTest.java`, and `ContactServiceTest.java` from Project One. The contact service stores contacts in memory and validates every field. The two JUnit 5 test classes check each requirement, including boundaries, null values, and invalid input. |
| `Project Two/` | `CS320 Project Two Draven Chen.docx`, the summary and reflections report. It covers my unit testing approach, test coverage, the testing techniques I used and did not use, and the mindset I tried to keep while testing. |

The Project One tests use JUnit 5. To run them, put the four files in a Java project with JUnit 5 on the build path, then run `ContactTest` and `ContactServiceTest`.

## Reflection

### How can I ensure that my code, program, or software is functional and secure?

I make sure code works by turning every requirement into a test before I trust it. In the contact service, each field has a test for a valid value, a test for null, and a test at the exact boundary. For example, a 30-character address is accepted and a 31-character address is rejected. A phone number has to be exactly ten digits, so one test sends a string of the right length that contains dashes. Negative tests do not stop at proving an exception was thrown. They also check that the bad value did not change the stored data. The full Project One suite has 87 passing tests and covers every line and branch of the six classes under test. I still treat coverage as a minimum, because a test can run a line without checking what it did. Security comes from the same habits. The classes validate input as soon as it arrives, so an object can never exist in an invalid state. The contact ID is `final` and has no setter, and a test uses reflection to prove no `setContactId` method exists. In the appointment class, dates are copied on the way in and out so outside code cannot change them. Going forward, I want tests committed with the code they cover and run automatically in continuous integration, so no change merges while a test is failing.

### How do I interpret user needs and incorporate them into a program?

I start by turning the customer's requirements into a short list of rules, each one specific enough to test, such as "the contact ID is at most 10 characters, cannot be null, and cannot be updated." Each test file opens by restating the rules it checks, and the tests are grouped under the requirement they prove. That makes it easy to see whether every need is covered and to trace a failing test back to the rule it protects. Project Two also showed me where my own reading of a requirement can get in the way. The requirements said a name cannot be null, and I treated that as the whole rule, so the code accepts an empty or all-space name. Whether that is acceptable is the customer's decision, not mine. Now I try to write down questions like that and ask them, instead of quietly filling the gap with my own guess.

### How do I approach designing software?

I keep each class responsible for one thing and put each rule in one place. `Contact` enforces the field rules, and `ContactService` enforces unique IDs and handles adding, deleting, and updating. The service updates fields through the `Contact` setters rather than around them, so validation cannot be skipped. A test confirms this by sending bad values through the service and checking that nothing changed. A `HashMap` keyed by ID makes duplicate checks fast, and one private lookup method serves every update and delete. I also design with testing in mind. Small classes with clear inputs and outputs are easy to test, a `@BeforeEach` method gives each test a fresh service, and helper methods and constants keep test data in one place. Throughout the course, I learned to treat my own code as likely to be wrong and to look for where it could break: at boundaries, in shared mutable objects, and in hidden dependencies such as the system clock. Designing with those weak spots in mind from the start is cheaper than finding them after the software ships.
