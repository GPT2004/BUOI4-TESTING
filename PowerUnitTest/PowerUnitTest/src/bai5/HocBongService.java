package bai5;

import java.util.ArrayList;
import java.util.List;

public class HocBongService {

    public List<HocVien> danhSachHocBong(List<HocVien> danhSach) {

        List<HocVien> ketQua = new ArrayList<>();

        for (HocVien hv : danhSach) {
            if (hv.datDieuKienHocBong()) {
                ketQua.add(hv);
            }
        }
        return ketQua;
    }
}
