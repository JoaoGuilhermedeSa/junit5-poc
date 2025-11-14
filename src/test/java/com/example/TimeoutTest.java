package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static java.time.Duration.ofMillis;
import static java.time.Duration.ofMinutes;

class TimeoutTest {

    @Test
    @Timeout(value = 100, unit = TimeUnit.MILLISECONDS)
    void failsIfExecutionTimeExceeds100Milliseconds() {
        // fails if execution time exceeds 100 milliseconds
    }

    @Test
    void testTimeout() {
        assertTimeout(ofMinutes(2), () -> {
            // Perform task that takes less than 2 minutes.
        });
    }

    @Test
    void testTimeoutPreemptively() {
        assertTimeoutPreemptively(ofMillis(10), () -> {
            // Perform task that takes less than 10 milliseconds.
            Thread.sleep(5);
        });
    }
}
