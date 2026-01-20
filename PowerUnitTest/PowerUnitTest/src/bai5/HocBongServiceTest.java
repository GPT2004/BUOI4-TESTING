package bai5;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.List;

public class HocBongServiceTest {

    @Test
    public void testHocVienDatHocBong() {
        HocVien hv = new HocVien("HV01", "Nguyen Van A", "HN", 8, 8, 9);
        assertTrue(hv.datDieuKienHocBong());
    }

    @Test
    public void testHocVienCoMonDuoi5() {
        HocVien hv = new HocVien("HV02", "Tran Thi B", "HCM", 9, 4, 9);
        assertFalse(hv.datDieuKienHocBong());
    }

    @Test
    public void testHocVienDiemTBThap() {
        HocVien hv = new HocVien("HV03", "Le Van C", "DN", 7, 8, 8);
        assertFalse(hv.datDieuKienHocBong());
    }

    @Test
    public void testDanhSachHocBong() {
        HocVien hv1 = new HocVien("HV01", "A", "HN", 8, 8, 9);
        HocVien hv2 = new HocVien("HV02", "B", "HCM", 9, 4, 9);
        HocVien hv3 = new HocVien("HV03", "C", "DN", 9, 9, 9);

        HocBongService service = new HocBongService();
        List<HocVien> result = service.danhSachHocBong(
                Arrays.asList(hv1, hv2, hv3));

        assertEquals(2, result.size());
    }
}
