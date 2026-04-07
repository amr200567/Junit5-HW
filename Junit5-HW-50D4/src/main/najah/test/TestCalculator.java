package main.najah.test;

import main.najah.code.Calculator;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Execution(ExecutionMode.CONCURRENT)
public class TestCalculator {

    Calculator calc;

    @BeforeAll
    static void initAll() {
        System.out.println("[BeforeAll] Starting Calculator tests");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("[AfterAll] Calculator tests complete");
    }

    @BeforeEach
    void setUp() {
        calc = new Calculator();
        System.out.println("[BeforeEach] Setup complete - Calculator instance ready");
    }

    @AfterEach
    void tearDown() {
        System.out.println("[AfterEach] Teardown complete");
    }

    @Test
    @Order(1)
    @DisplayName("add: two positive numbers")
    void testAddTwoNumbers() {
        assertEquals(8, calc.add(3, 5));
    }

    @Test
    @Order(2)
    @DisplayName("add: multiple varargs numbers")
    void testAddMultipleNumbers() {
        assertEquals(15, calc.add(1, 2, 3, 4, 5));
    }

    @Test
    @Order(3)
    @DisplayName("add: no arguments returns 0")
    void testAddNoArgs() {
        assertEquals(0, calc.add());
    }

    @Test
    @Order(4)
    @DisplayName("add: negative numbers")
    void testAddNegative() {
        assertEquals(-5, calc.add(-2, -3));
    }

    @ParameterizedTest
    @CsvSource({ "1,2,3", "0,0,0", "-1,1,0", "10,20,30" })
    @Order(5)
    @DisplayName("add: parameterized test")
    void testAddParameterized(int a, int b, int expected) {
        assertEquals(expected, calc.add(a, b));
    }

    @Test
    @Order(6)
    @Timeout(1)
    @DisplayName("add: timeout test - must finish within 1 second")
    void testAddTimeout() {
        assertEquals(100, calc.add(50, 50));
    }

    @Test
    @Order(7)
    @DisplayName("divide: valid division result")
    void testDivideValid() {
        assertEquals(5, calc.divide(20, 4));
    }

    @Test
    @Order(8)
    @DisplayName("divide: by zero throws ArithmeticException")
    void testDivideByZero() {
        assertThrows(ArithmeticException.class,
                () -> calc.divide(10, 0));
    }

    @Test
    @Order(9)
    @DisplayName("divide: multiple assertions - valid AND exception")
    void testDivideMultipleAssertions() {
        assertEquals(2, calc.divide(10, 5));
        assertThrows(ArithmeticException.class, () -> calc.divide(7, 0));
    }

    @Test
    @Order(10)
    @DisplayName("factorial: 0! equals 1")
    void testFactorialZero() {
        assertEquals(1, calc.factorial(0));
    }

    @Test
    @Order(11)
    @DisplayName("factorial: 5! equals 120")
    void testFactorialFive() {
        assertEquals(120, calc.factorial(5));
    }

    @Test
    @Order(12)
    @DisplayName("factorial: negative input throws IllegalArgumentException")
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.factorial(-1));
    }

    @Test
    @Order(13)
    @DisplayName("factorial: multiple assertions - valid and invalid")
    void testFactorialMultipleAssertions() {
        assertEquals(6, calc.factorial(3));
        assertThrows(IllegalArgumentException.class, () -> calc.factorial(-5));
    }

    @Test
    @Order(14)
    @Disabled("Intentionally failing: expected value 99 is wrong. Fix: change 99 → 10 because add(4,6) = 10.")
    @DisplayName("[DISABLED] Intentionally wrong assertion")
    void testIntentionallyFailing() {
        assertEquals(99, calc.add(4, 6));
    }
}

