package org.mavensample;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SimpleMathTest {

    @Test
    public void testAdd() {
        assertEquals(5, SimpleMath.add(2, 3));
        assertEquals(-1, SimpleMath.add(-2, 1));
    }

    @Test
    public void testSub() {
        assertEquals(1, SimpleMath.sub(3, 2));
        assertEquals(-3, SimpleMath.sub(-2, 1));
    }

    @Test
    public void testMult() {
        assertEquals(6, SimpleMath.mult(2, 3));
        assertEquals(-2, SimpleMath.mult(-2, 1));
        assertEquals(0, SimpleMath.mult(0, 5));
    }

    @Test
    public void testDiv() {
        assertEquals(2, SimpleMath.div(6, 3));
        assertEquals(-2, SimpleMath.div(-6, 3));
    }

    @Test
    public void testDivByZero() {
        assertThrows(ArithmeticException.class, () -> {
            SimpleMath.div(5, 0);
        });
    }

    @Test
    public void testIsPositive() {
        assertTrue(SimpleMath.isPositive(5));
        assertFalse(SimpleMath.isPositive(0));
        assertFalse(SimpleMath.isPositive(-1));
    }
}


