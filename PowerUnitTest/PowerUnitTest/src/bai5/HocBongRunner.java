package bai5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class HocBongRunner {

    public static void main(String[] args) {

        String filePath = "src/bai5/hocvien.csv";
        List<HocVien> danhSach = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line = br.readLine(); // bỏ header

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                String ma = data[0];
                String ten = data[1];
                String que = data[2];
                double d1 = Double.parseDouble(data[3]);
                double d2 = Double.parseDouble(data[4]);
                double d3 = Double.parseDouble(data[5]);

                danhSach.add(new HocVien(ma, ten, que, d1, d2, d3));
            }

            HocBongService service = new HocBongService();
            List<HocVien> hocBong = service.danhSachHocBong(danhSach);

            System.out.println("===== DANH SACH HOC VIEN NHAN HOC BONG =====");
            for (HocVien hv : hocBong) {
                System.out.println("- " + hv.getHoTen());
            }
            System.out.println("Tong so hoc vien nhan hoc bong: "
                    + hocBong.size());

            // ===== PHẦN THÊM =====
            int tongHocVien = danhSach.size();
            int soKhongNhan = tongHocVien - hocBong.size();

            System.out.println("Tong so hoc vien: " + tongHocVien);
            System.out.println("So hoc vien KHONG nhan hoc bong: "
                    + soKhongNhan);

        } catch (Exception e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
    }
}
