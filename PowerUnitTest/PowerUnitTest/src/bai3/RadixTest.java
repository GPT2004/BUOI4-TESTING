package bai3;

import org.junit.Test;
import static org.junit.Assert.*;

public class RadixTest {

    @Test
    public void testConvertValid() {
        Radix r = new Radix(31);
        String result = r.convertDecimalToAnother(16);
        assertEquals("1F", result);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeNumber() {
        new Radix(-5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidRadix() {
        Radix r = new Radix(10);
        r.convertDecimalToAnother(20);
    }
}
