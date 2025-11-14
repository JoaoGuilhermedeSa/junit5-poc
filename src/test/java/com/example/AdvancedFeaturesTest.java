package com.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.Extension;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolver;
import org.junit.jupiter.api.extension.TestTemplateInvocationContext;
import org.junit.jupiter.api.extension.TestTemplateInvocationContextProvider;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

@DisplayName("Advanced JUnit 5 Features")
class AdvancedFeaturesTest {

    @Nested
    @DisplayName("Nested tests for grouping")
    class NestedTest {

        @Test
        @DisplayName("A test inside a nested class")
        void nested() {
            assertTrue(true);
        }
    }

    @Test
    @Tag("fast")
    @DisplayName("A tagged test")
    void taggedTest() {
        // This test can be filtered by the "fast" tag
    }

    @RepeatedTest(5)
    @DisplayName("A repeated test")
    void repeatedTest(RepetitionInfo repetitionInfo) {
        System.out.println("Repetition #" + repetitionInfo.getCurrentRepetition());
        assertTrue(repetitionInfo.getCurrentRepetition() > 0);
    }

    @TestFactory
    @DisplayName("A dynamic test factory")
    Stream<DynamicTest> dynamicTests() {
        return Stream.of(
            dynamicTest("Dynamic test 1", () -> assertEquals(2, 1 + 1)),
            dynamicTest("Dynamic test 2", () -> assertTrue(true))
        );
    }

    @TestTemplate
    @DisplayName("A test template")
    @ExtendWith(MyTestTemplateInvocationContextProvider.class)
    void testTemplate(String parameter) {
        assertEquals("value", parameter);
    }
}

class MyTestTemplateInvocationContextProvider implements TestTemplateInvocationContextProvider {
    @Override
    public boolean supportsTestTemplate(ExtensionContext context) {
        return true;
    }

    @Override
    public Stream<TestTemplateInvocationContext> provideTestTemplateInvocationContexts(ExtensionContext context) {
        return Stream.of(new MyTestTemplateInvocationContext());
    }
}

class MyTestTemplateInvocationContext implements TestTemplateInvocationContext {
    @Override
    public String getDisplayName(int invocationIndex) {
        return "Invocation #" + invocationIndex;
    }

    @Override
    public java.util.List<Extension> getAdditionalExtensions() {
        return java.util.Collections.singletonList(new ParameterResolver() {
            @Override
            public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) {
                return parameterContext.getParameter().getType().equals(String.class);
            }

            @Override
            public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) {
                return "value";
            }
        });
    }
}
