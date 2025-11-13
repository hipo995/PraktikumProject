package org.mavensample;

public class SimpleMath {

    /**
     * Adds two values.
     * @param x x
     * @param y y
     * @return x + y
     */
    public static int add(int x, int y) {
        return x + y;
    }

    /**
     * Subtracts two values.
     * @param x x
     * @param y y
     * @return x - y
     */
    public static int sub(int x, int y) {
        return x - y;
    }

    /**
     * Multiplies two values.
     * @param x x
     * @param y y
     * @return x * y
     */
    public static int mult(int x, int y) {
        return x * y;
    }

    /**
     * Divides two values.
     * @param x x
     * @param y y
     * @return x / y
     * @throws ArithmeticException if y is zero
     */
    public static int div(int x, int y) {
        if(y == 0) {
            throw new ArithmeticException("You must not divide by 0.");
        }
        return x / y;
    }

    /**
     * Checks whether a value is positive.
     * @param x x
     * @return true if value is > 0
     */
    public static boolean isPositive(int x) {
        return x > 0;
    }
}


