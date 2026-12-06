package travis_ci_tutorial_java;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class SimpleCalculatorTest {
    @Test
    public void testAdd() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(2, calc.add(1, 1));
    }

    @Test
    public void testMinus() {
        assertEquals(2, new SimpleCalculator().minus(5, 3));
        assertEquals(-2, new SimpleCalculator().minus(3, 5));
    }

    @Test
    public void testMultiply() {
        assertEquals(42, new SimpleCalculator().multiply(6, 7));
        assertEquals(0, new SimpleCalculator().multiply(9, 0));
    }

    @Test
    public void testDivide() {
        assertEquals(4, new SimpleCalculator().divide(20, 5));
        assertEquals(2, new SimpleCalculator().divide(5, 2));
    }

    @Test(expected = ArithmeticException.class)
    public void testDivideByZero() {
        new SimpleCalculator().divide(10, 0);
    }
}
