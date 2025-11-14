# JUnit 5 Proof of Concept

This project serves as a comprehensive Proof of Concept (POC) for JUnit 5, showcasing a wide array of its features. It's designed to help developers understand and utilize the modern testing capabilities offered by JUnit Jupiter.

## Features Demonstrated

This POC covers the following JUnit 5 features:

*   **Basic Test Structure:** `@Test`, `@DisplayName`, `@BeforeEach`, `@AfterEach`, `@BeforeAll`, `@AfterAll`.
*   **Assertions:** `assertEquals`, `assertTrue`, `assertFalse`, `assertNotNull`, `assertNull`, `assertThrows`, `assertAll`.
*   **Disabled Tests:** `@Disabled` for temporarily skipping tests.
*   **Nested Tests:** `@Nested` classes for better test organization.
*   **Test Tagging:** `@Tag` for categorizing and filtering tests.
*   **Repeated Tests:** `@RepeatedTest` for running a test multiple times.
*   **Dynamic Tests:** `@TestFactory` for generating tests at runtime.
*   **Test Templates:** `@TestTemplate` for flexible test case generation.
*   **Parameterized Tests:** `@ParameterizedTest` with various argument sources:
    *   `@ValueSource`
    *   `@EnumSource`
    *   `@MethodSource`
    *   `@CsvSource`
    *   `@CsvFileSource`
    *   `@ArgumentsSource` (custom argument provider)
*   **Conditional Test Execution:**
    *   `@EnabledOnOs`, `@DisabledOnOs`
    *   `@EnabledOnJre`, `@DisabledOnJre`, `@EnabledForJreRange`
    *   `@EnabledIfSystemProperty`, `@DisabledIfSystemProperty`
    *   `@EnabledIfEnvironmentVariable`, `@DisabledIfEnvironmentVariable`
*   **Assumptions:** `assumeTrue`, `assumingThat` for conditionally executing test code.
*   **Timeouts:** `@Timeout`, `assertTimeout`, `assertTimeoutPreemptively` for enforcing test execution limits.
*   **Test Interfaces:** Using default methods in interfaces for shared test logic.
*   **Dependency Injection:** Injecting `TestInfo` and `TestReporter` into test methods.

## Project Structure

```
.
├── pom.xml
└── src
    └── test
        ├── java
        │   └── com
        │       └── example
        │           ├── AdvancedFeaturesTest.java
        │           ├── AssumptionsTest.java
        │           ├── BasicFeaturesTest.java
        │           ├── ConditionalExecutionTest.java
        │           ├── DependencyInjectionTest.java
        │           ├── MyArgumentsProvider.java
        │           ├── ParameterizedFeaturesTest.java
        │           ├── TestInterfacesTest.java
        │           └── TimeoutTest.java
        └── resources
            └── test.csv
```

## Prerequisites

To run this project, you need:

*   **Java Development Kit (JDK) 11 or higher:** The project is configured to use Java 11.
*   **Apache Maven:** For building the project and running tests.

## How to Run

Follow these steps to get the project up and running:

1.  **Clone the repository:**
    ```bash
    git clone <repository-url>
    cd junit5-pioneers # or whatever your project directory is named
    ```

2.  **Build the project and run tests:**
    Navigate to the project's root directory (where `pom.xml` is located) and execute the following Maven command:
    ```bash
    mvn test
    ```

    Maven will compile the test classes and execute all the JUnit 5 tests.

## Expected Test Output

When you run `mvn test`, you will see output from the various tests.
*   Some tests, like those in `BasicFeaturesTest` and `TestInterfacesTest`, will print messages to the console during their lifecycle (`Before all tests`, `Before each test`, etc.).
*   `AdvancedFeaturesTest` will show output for repeated tests and dynamic tests.
*   `ConditionalExecutionTest` will show some tests being skipped based on your operating system, JRE version, or environment variables. For example, `onWindows()` will only run on Windows, and `onlyIfEnvironmentVariableIsSet()` will only run if you set an environment variable named `ENV` to `test` (e.g., `ENV=test mvn test`).
*   `AssumptionsTest` will show tests being skipped if their assumptions are not met.
*   `DependencyInjectionTest` will publish entries to the test reporter, which might be visible in the detailed Surefire reports.

The final output should indicate a `BUILD SUCCESS` with all tests passing (some might be skipped, which is expected for conditional tests and assumptions).
