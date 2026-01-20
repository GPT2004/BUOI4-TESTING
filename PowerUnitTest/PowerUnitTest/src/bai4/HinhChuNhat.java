package bai4;

public class HinhChuNhat {

    private Diem topLeft;
    private Diem bottomRight;

    public HinhChuNhat(Diem topLeft, Diem bottomRight) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
    }

    public double dienTich() {
        double width = bottomRight.getX() - topLeft.getX();
        double height = topLeft.getY() - bottomRight.getY();
        return width * height;
    }

    public boolean giaoNhau(HinhChuNhat other) {

        if (this.bottomRight.getX() <= other.topLeft.getX()
                || other.bottomRight.getX() <= this.topLeft.getX()
                || this.topLeft.getY() <= other.bottomRight.getY()
                || other.topLeft.getY() <= this.bottomRight.getY()) {
            return false;
        }
        return true;
    }
}
