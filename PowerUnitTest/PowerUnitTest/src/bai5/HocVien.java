package bai5;

public class HocVien {

    private String maHV;
    private String hoTen;
    private String queQuan;
    private double diem1;
    private double diem2;
    private double diem3;

    public HocVien(String maHV, String hoTen, String queQuan,
                   double diem1, double diem2, double diem3) {
        this.maHV = maHV;
        this.hoTen = hoTen;
        this.queQuan = queQuan;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
    }

    public double diemTrungBinh() {
        return (diem1 + diem2 + diem3) / 3;
    }

    public boolean datDieuKienHocBong() {
        return diemTrungBinh() >= 8.0
                && diem1 >= 5
                && diem2 >= 5
                && diem3 >= 5;
    }

    public String getHoTen() {
        return hoTen;
    }
}
