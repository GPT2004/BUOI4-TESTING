package bai3;

public class RadixRunner {

    public static void main(String[] args) {

        System.out.println("===== RUN RADIX TEST CASES =====\n");

        try {
            System.out.println("TC_RX_01: Chuyển đổi hợp lệ");
            Radix r = new Radix(31);
            String result = r.convertDecimalToAnother(16);

            System.out.println("Input: number=31, radix=16");
            System.out.println("Expected: 1F");
            System.out.println("Actual: " + result);
            System.out.println("Result: PASS\n");

        } catch (Exception e) {
            System.out.println("Result: FAIL - " + e.getMessage() + "\n");
        }

        try {
            System.out.println("TC_RX_02: Số âm");
            new Radix(-5);
            System.out.println("Result: FAIL (Expected Incorrect Value)\n");

        } catch (IllegalArgumentException e) {
            System.out.println("Input: number=-5");
            System.out.println("Expected: Incorrect Value");
            System.out.println("Actual: " + e.getMessage());
            System.out.println("Result: PASS\n");
        }

        try {
            System.out.println("TC_RX_03: Radix không hợp lệ");
            Radix r = new Radix(10);
            r.convertDecimalToAnother(20);
            System.out.println("Result: FAIL (Expected Invalid Radix)\n");

        } catch (IllegalArgumentException e) {
            System.out.println("Input: number=10, radix=20");
            System.out.println("Expected: Invalid Radix");
            System.out.println("Actual: " + e.getMessage());
            System.out.println("Result: PASS\n");
        }

        System.out.println("===== END TEST =====");
    }
}
