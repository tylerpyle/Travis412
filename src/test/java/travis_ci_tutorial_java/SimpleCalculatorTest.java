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
}
