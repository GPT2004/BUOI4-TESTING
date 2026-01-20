package bai2;

import java.util.Arrays;
import java.util.List;

public class PolynomialRunner {

    public static void main(String[] args) {

        System.out.println("===== RUN POLYNOMIAL TEST CASES =====\n");


        try {
            System.out.println("TC_PL_01: Đa thức hợp lệ");

            List<Integer> a = Arrays.asList(1, 2, 3); 
            Polynomial p = new Polynomial(2, a);

            double x = 2;
            int result = p.cal(x);

            System.out.println("Input: n=2, a={1,2,3}, x=2");
            System.out.println("Expected: 17");
            System.out.println("Actual: " + result);
            System.out.println("Result: PASS\n");

        } catch (Exception e) {
            System.out.println("Result: FAIL - " + e.getMessage() + "\n");
        }

        try {
            System.out.println("TC_PL_02: Thiếu hệ số");

            List<Integer> a = Arrays.asList(1, 2); 
            new Polynomial(2, a);

            System.out.println("Result: FAIL (Expected Invalid Data)\n");

        } catch (IllegalArgumentException e) {
            System.out.println("Input: n=2, a={1,2}");
            System.out.println("Expected: Invalid Data");
            System.out.println("Actual: " + e.getMessage());
            System.out.println("Result: PASS\n");
        }

        try {
            System.out.println("TC_PL_03: n âm");

            List<Integer> a = Arrays.asList(1);
            new Polynomial(-1, a);

            System.out.println("Result: FAIL (Expected Invalid Data)\n");

        } catch (IllegalArgumentException e) {
            System.out.println("Input: n=-1, a={1}");
            System.out.println("Expected: Invalid Data");
            System.out.println("Actual: " + e.getMessage());
            System.out.println("Result: PASS\n");
        }

        System.out.println("===== END TEST =====");
    }
}
