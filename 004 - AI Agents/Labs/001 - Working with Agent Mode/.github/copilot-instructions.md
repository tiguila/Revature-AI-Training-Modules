# Project conventions

- Java 21 with Maven. No libraries beyond JUnit.
- Run all tests with `mvn test`, or one test class with `mvn test -Dtest=ClassName`.
- Tests use JUnit Jupiter and its `Assertions` class. One behavior per test method.
- Change only the files the task names. Never change an existing test to make it pass.
