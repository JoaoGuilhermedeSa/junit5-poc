package com.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

import static org.junit.jupiter.api.Assertions.assertTrue;

class TestInterfacesTest implements TestLifecycleLogger {

    @Test
    void testDefaultMethod() {
        assertTrue(true);
    }
}

interface TestLifecycleLogger {

    @BeforeEach
    default void beforeEach(TestInfo testInfo) {
        System.out.println("Before each test: " + testInfo.getDisplayName());
    }

    @AfterEach
    default void afterEach(TestInfo testInfo) {
        System.out.println("After each test: " + testInfo.getDisplayName());
    }
}
