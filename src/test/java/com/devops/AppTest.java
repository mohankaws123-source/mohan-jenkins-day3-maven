
package com.devops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    App app = new App();

    // Test Case 1: Addition
    @Test
    public void testAddition() {
        assertEquals(30, app.add(10, 20));
    }

    // Test Case 2: Subtraction
    @Test
    public void testSubtraction() {
        assertEquals(10, app.subtract(20, 10));
    }

    // Test Case 3: Multiplication
    @Test
    public void testMultiplication() {
        assertEquals(100, app.multiply(10, 10));
    }
}
