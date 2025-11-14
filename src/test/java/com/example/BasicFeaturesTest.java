package com.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Basic JUnit 5 Features")
class BasicFeaturesTest {

    @BeforeAll
    static void setupAll() {
        System.out.println("Before all tests in the class");
    }

    @BeforeEach
    void setup() {
        System.out.println("Before each test");
    }

    @Test
    @DisplayName("A basic test method")
    void basicTest() {
        assertTrue(true, "This should always be true");
    }

    @Test
    @DisplayName("Another basic test with assertions")
    void testAssertions() {
        assertAll("Multiple Assertions",
            () -> assertEquals(2, 1 + 1),
            () -> assertNotNull(new Object()),
            () -> assertFalse(false, "This should be false")
        );
    }

    @Test
    @Disabled("This test is disabled for demonstration")
    void disabledTest() {
        fail("This test should be disabled");
    }

    @Test
    @DisplayName("Test that throws an exception")
    void exceptionTest() {
        assertThrows(RuntimeException.class, () -> {
            throw new RuntimeException("This is an expected exception");
        });
    }

    @AfterEach
    void tearDown() {
        System.out.println("After each test");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("After all tests in the class");
    }
}
