package bai4;

import org.junit.Test;
import static org.junit.Assert.*;

public class HinhChuNhatTest {

    @Test
    public void testDienTich() {
        Diem tl = new Diem(0, 5);
        Diem br = new Diem(4, 1);
        HinhChuNhat hcn = new HinhChuNhat(tl, br);

        assertEquals(16, hcn.dienTich(), 0.0001);
    }

    @Test
    public void testGiaoNhau() {
        HinhChuNhat h1 = new HinhChuNhat(
                new Diem(0, 5),
                new Diem(4, 1)
        );

        HinhChuNhat h2 = new HinhChuNhat(
                new Diem(2, 4),
                new Diem(6, 0)
        );

        assertTrue(h1.giaoNhau(h2));
    }

    @Test
    public void testKhongGiaoNhau() {
        HinhChuNhat h1 = new HinhChuNhat(
                new Diem(0, 5),
                new Diem(4, 1)
        );

        HinhChuNhat h2 = new HinhChuNhat(
                new Diem(5, 4),
                new Diem(8, 1)
        );

        assertFalse(h1.giaoNhau(h2));
    }
}
