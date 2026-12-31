# Software Engineering Lab 3 — Unit Testing and TDD

A compact **Java 17 / JUnit 5** coursework project demonstrating test-driven
development through a password-validator exercise. Its value is the progression
from a failing test to a minimal implementation, recorded in the Git history and
the original lab report.

**Team:** Sara Ghazavi and Zahra Ghassabi.

## What this repository demonstrates

- Incremental Red–Green development with tests added before the corresponding
  validation rules.
- Five JUnit 5 unit tests written using Arrange–Act–Assert.
- An isolated validation method with explicit accepted/rejected examples.
- Maven-based compilation and test execution.
- A Persian lab report with development steps, coverage discussion and answers
  to the course questions.

## Validator rules

`PasswordValidator.isValid(String)` accepts a non-null string when its length is
at least eight and it contains a digit and an uppercase character. The code uses
Java's `Character.isDigit` and `Character.isUpperCase` checks.

| Existing test case | Expected result |
| --- | --- |
| A password shorter than eight characters | Rejected |
| A null password | Rejected |
| A password without a digit | Rejected |
| A password without an uppercase character | Rejected |
| A password satisfying all three checks | Accepted |

The intentionally small scope makes this a focused testing example.

## Run the tests

Use JDK 17 or newer and Maven. From the repository root:

```sh
mvn test
```

Maven writes compiled output and test reports to the ignored `target/` directory.
The project is a validator-and-tests exercise; its normal entry point for review
is the test suite.

## Files and report

| Path | Purpose |
| --- | --- |
| [PasswordValidator.java](src/main/java/selab/PasswordValidator.java) | Validation implementation |
| [PasswordValidatorTest.java](src/test/java/selab/PasswordValidatorTest.java) | Five existing JUnit tests |
| [pom.xml](pom.xml) | Java 17 release target, JUnit 5 and Surefire configuration |
| [Full lab report — فارسی](docs/lab-report.md) | Original submitted report and development evidence |

The report's coverage discussion records the original lab session; the Maven
configuration currently runs JUnit tests without an automated coverage plugin.

## Course context

This repository is retained as a **software-testing coursework example**. The
original report preserves both team members' contributions and the historical
[Hamgit mirror](https://hamgit.ir/selab-team-ghazavi-ghassabi/selab-ex3-test).
The implementation, tests and build configuration are unchanged by this
documentation update.
