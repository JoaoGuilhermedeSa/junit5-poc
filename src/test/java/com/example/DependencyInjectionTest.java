package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.TestReporter;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DependencyInjectionTest {

    @Test
    void test(TestInfo testInfo, TestReporter testReporter) {
        assertEquals("test", testInfo.getTestMethod().get().getName());
        testReporter.publishEntry("a key", "a value");
    }
}
