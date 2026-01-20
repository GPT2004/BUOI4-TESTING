package bai2;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.List;

public class PolynomialTest {


    @Test
    public void testValidPolynomial() {
        List<Integer> a = Arrays.asList(1, 2, 3); 
        Polynomial p = new Polynomial(2, a);

        int result = p.cal(2); 
        assertEquals(17, result);
    }

   
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidCoefficientCount() {
        List<Integer> a = Arrays.asList(1, 2); 
        new Polynomial(2, a);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeDegree() {
        List<Integer> a = Arrays.asList(1);
        new Polynomial(-1, a);
    }
}
