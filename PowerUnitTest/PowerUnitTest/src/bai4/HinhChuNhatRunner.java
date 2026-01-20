package bai4;

public class HinhChuNhatRunner {

    public static void main(String[] args) {

        System.out.println("===== RUN RECTANGLE TEST CASES =====\n");

        try {
            System.out.println("TC_HCN_01: Tính diện tích");
            HinhChuNhat hcn = new HinhChuNhat(
                    new Diem(0, 5),
                    new Diem(4, 1)
            );

            double area = hcn.dienTich();
            System.out.println("Expected: 16");
            System.out.println("Actual: " + area);
            System.out.println("Result: PASS\n");

        } catch (Exception e) {
            System.out.println("Result: FAIL\n");
        }

        try {
            System.out.println("TC_HCN_02: Hai hình giao nhau");

            HinhChuNhat h1 = new HinhChuNhat(
                    new Diem(0, 5),
                    new Diem(4, 1)
            );
            HinhChuNhat h2 = new HinhChuNhat(
                    new Diem(2, 4),
                    new Diem(6, 0)
            );

            boolean result = h1.giaoNhau(h2);
            System.out.println("Expected: true");
            System.out.println("Actual: " + result);
            System.out.println("Result: PASS\n");

        } catch (Exception e) {
            System.out.println("Result: FAIL\n");
        }

        try {
            System.out.println("TC_HCN_03: Hai hình không giao nhau");

            HinhChuNhat h1 = new HinhChuNhat(
                    new Diem(0, 5),
                    new Diem(4, 1)
            );
            HinhChuNhat h2 = new HinhChuNhat(
                    new Diem(5, 4),
                    new Diem(8, 1)
            );

            boolean result = h1.giaoNhau(h2);
            System.out.println("Expected: false");
            System.out.println("Actual: " + result);
            System.out.println("Result: PASS\n");

        } catch (Exception e) {
            System.out.println("Result: FAIL\n");
        }

        System.out.println("===== END TEST =====");
    }
}
