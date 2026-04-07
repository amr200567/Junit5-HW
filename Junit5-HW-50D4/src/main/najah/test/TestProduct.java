package main.najah.test;

import main.najah.code.Product;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Product Tests")
public class TestProduct {

    Product product;

    @BeforeAll
    static void initAll() {
        System.out.println("[BeforeAll] Starting Product tests");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("[AfterAll] Product tests complete");
    }

    @BeforeEach
    void setUp() {
        product = new Product("Apple", 100.0);
        System.out.println("[BeforeEach] Setup complete - Product(Apple, 100.0) created");
    }

    @AfterEach
    void tearDown() {
        System.out.println("[AfterEach] Teardown complete");
    }


    @Test
    @DisplayName("constructor: valid product stores name and price")
    void testValidProduct() {
        assertEquals("Apple", product.getName());
        assertEquals(100.0, product.getPrice(), 0.001);
    }

    @Test
    @DisplayName("constructor: negative price throws IllegalArgumentException")
    void testNegativePriceThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("Bad", -1.0));
    }

    @Test
    @DisplayName("constructor: zero price is valid (boundary)")
    void testZeroPriceValid() {
        Product p = new Product("Free", 0.0);
        assertEquals(0.0, p.getPrice(), 0.001);
    }

    @Test
    @DisplayName("applyDiscount: valid discount (10%) stored correctly")
    void testApplyValidDiscount() {
        product.applyDiscount(10);
        assertEquals(10.0, product.getDiscount(), 0.001);
    }

    @Test
    @DisplayName("applyDiscount: discount 0 (boundary) is valid")
    void testApplyZeroDiscount() {
        product.applyDiscount(0);
        assertEquals(0.0, product.getDiscount(), 0.001);
    }

    @Test
    @DisplayName("applyDiscount: discount 50 (boundary) is valid")
    void testApplyMaxDiscount() {
        product.applyDiscount(50);
        assertEquals(50.0, product.getDiscount(), 0.001);
    }

    @Test
    @DisplayName("applyDiscount: discount > 50 throws IllegalArgumentException")
    void testDiscountOver50Throws() {
        assertThrows(IllegalArgumentException.class,
                () -> product.applyDiscount(51));
    }

    @Test
    @DisplayName("applyDiscount: negative discount throws IllegalArgumentException")
    void testNegativeDiscountThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> product.applyDiscount(-1));
    }

    @ParameterizedTest
    @CsvSource({
        "0,  100.0",
        "10,  90.0",
        "25,  75.0",
        "50,  50.0"
    })
    @DisplayName("applyDiscount: parameterized final price test")
    void testFinalPriceParameterized(double discount, double expectedFinalPrice) {
        product.applyDiscount(discount);
        assertEquals(expectedFinalPrice, product.getFinalPrice(), 0.001);
    }

    @Test
    @Timeout(1)
    @DisplayName("applyDiscount: timeout test")
    void testApplyDiscountTimeout() {
        product.applyDiscount(20);
        assertEquals(80.0, product.getFinalPrice(), 0.001);
    }

    @Test
    @DisplayName("getFinalPrice: no discount applied returns full price")
    void testFinalPriceNoDiscount() {
        assertEquals(100.0, product.getFinalPrice(), 0.001);
    }

    @Test
    @DisplayName("getFinalPrice: with discount calculates correctly")
    void testFinalPriceWithDiscount() {
        product.applyDiscount(30);
        assertEquals(70.0, product.getFinalPrice(), 0.001);
    }

    @Test
    @DisplayName("multiple assertions: valid product + invalid discount throws")
    void testMultipleAssertions() {
        assertEquals("Apple", product.getName());
        assertEquals(100.0, product.getPrice(), 0.001);
        assertThrows(IllegalArgumentException.class, () -> product.applyDiscount(-10));
        assertThrows(IllegalArgumentException.class, () -> product.applyDiscount(99));
    }
}
