# JUnit 5 Proof of Concept

This project serves as a comprehensive Proof of Concept (POC) for JUnit 5, showcasing a wide array of its features. It's designed to help developers understand and utilize the modern testing capabilities offered by JUnit Jupiter. The main goal of this project is to provide a hands-on, practical guide to the key features of JUnit 5. By exploring the various test classes, developers can quickly grasp how to write more robust, readable, and maintainable tests.

## Features Demonstrated

This POC covers the following JUnit 5 features, grouped by category:

### Basic Test Lifecycle
*   **Structure:** `@Test`, `@DisplayName`, `@BeforeEach`, `@AfterEach`, `@BeforeAll`, `@AfterAll`.
*   **Assertions:** `assertEquals`, `assertTrue`, `assertFalse`, `assertNotNull`, `assertNull`, `assertThrows`, `assertAll`.
*   **Disabling Tests:** `@Disabled` for temporarily skipping tests.

### Advanced Test Structures
*   **Nested Tests:** `@Nested` classes for better test organization.
*   **Test Tagging:** `@Tag` for categorizing and filtering tests.
*   **Repeated Tests:** `@RepeatedTest` for running a test multiple times.
*   **Dynamic Tests:** `@TestFactory` for generating tests at runtime.
*   **Test Templates:** `@TestTemplate` for flexible test case generation.

### Parameterized and Data-Driven Tests
*   **Parameterized Tests:** `@ParameterizedTest` with various argument sources:
    *   `@ValueSource`
    *   `@EnumSource`
    *   `@MethodSource`
    *   `@CsvSource`
    *   `@CsvFileSource`
    *   `@ArgumentsSource` (custom argument provider)

### Conditional Test Execution
*   **OS-Based:** `@EnabledOnOs`, `@DisabledOnOs`
*   **JRE-Based:** `@EnabledOnJre`, `@DisabledOnJre`, `@EnabledForJreRange`
*   **System Property-Based:** `@EnabledIfSystemProperty`, `@DisabledIfSystemProperty`
*   **Environment Variable-Based:** `@EnabledIfEnvironmentVariable`, `@DisabledIfEnvironmentVariable`
*   **Assumptions:** `assumeTrue`, `assumingThat` for conditionally executing test code.

### Advanced Features
*   **Timeouts:** `@Timeout`, `assertTimeout`, `assertTimeoutPreemptively` for enforcing test execution limits.
*   **Test Interfaces:** Using `default` methods in interfaces for shared test logic.
*   **Dependency Injection:** Injecting `TestInfo` and `TestReporter` into test methods.
*   **Execution Order:** `@TestMethodOrder` and `@Order` to specify the execution order of tests.

## Project Structure

The project follows a standard Maven layout:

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
        │           ├── ExecutionOrderTest.java
        │           ├── MyArgumentsProvider.java
        │           ├── ParameterizedFeaturesTest.java
        │           ├── TestInterfacesTest.java
        │           └── TimeoutTest.java
        └── resources
            └── test.csv
```

## Prerequisites

To build and run this project, you will need:

*   **Java Development Kit (JDK) 11 or higher**
*   **Apache Maven**

## How to Run

1.  **Clone the repository:**
    ```bash
    git clone <repository-url>
    cd junit5
    ```

2.  **Run the tests:**
    Navigate to the project's root directory and execute the following Maven command:
    ```bash
    mvn test
    ```
    Maven will compile the test classes and run all the JUnit 5 tests.

## Expected Test Output

When you run `mvn test`, you will see output from the various tests.
*   Lifecycle messages (e.g., "Before all tests," "After each test") will be printed to the console.
*   `AdvancedFeaturesTest` will show output for repeated and dynamic tests.
*   `ConditionalExecutionTest` will skip tests based on your OS, JRE, and environment variables.
*   `AssumptionsTest` will skip tests if their assumptions are not met.
*   `ExecutionOrderTest` will print messages indicating the order in which the tests are run.

The build should complete with a `BUILD SUCCESS` message, with some tests being skipped as expected.