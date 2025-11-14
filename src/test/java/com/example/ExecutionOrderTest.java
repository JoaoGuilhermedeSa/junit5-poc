package com.example;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ExecutionOrderTest {

    @Test
    @Order(1)
    void firstTest() {
        System.out.println("Executing first test (Order 1)");
        assertTrue(true);
    }

    @Test
    @Order(2)
    void secondTest() {
        System.out.println("Executing second test (Order 2)");
        assertTrue(true);
    }

    @Test
    @Order(3)
    void thirdTest() {
        System.out.println("Executing third test (Order 3)");
        assertTrue(true);
    }

    @Test
    @Order(4)
    void fourthTest() {
        System.out.println("Executing fourth test (Order 4)");
        assertTrue(true);
    }
}
