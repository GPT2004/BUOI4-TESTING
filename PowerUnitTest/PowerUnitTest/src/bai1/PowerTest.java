package bai1;

import org.junit.Test;
import static org.junit.Assert.*;

public class PowerTest {

    @Test
    public void testWhenNEquals0() {
        double result = Power.power(5, 0);
        assertEquals(1.0, result, 0.0001);
    }

    @Test
    public void testWhenNPositive() {
        double result = Power.power(2, 3);
        assertTrue(result > 0);  
    }

    @Test
    public void testWhenNNegative() {
        double result = Power.power(2, -3);
        assertTrue(result < 1);   
    }
}
