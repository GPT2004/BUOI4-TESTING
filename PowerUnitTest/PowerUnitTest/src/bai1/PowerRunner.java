package bai1;

public class PowerRunner {

    public static void main(String[] args) {

        double[][] testData = {
            {5, 0},
            {2, 3},
            {2, -3}
        };

        System.out.println("===== POWER FUNCTION RESULT =====");

        for (double[] data : testData) {
            double x = data[0];
            int n = (int) data[1];

            double result = Power.power(x, n);

            System.out.println("Input: x = " + x + ", n = " + n
                    + " → Result = " + result);
        }
    }
}
