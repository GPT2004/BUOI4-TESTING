package bai2;

import java.util.List;

public class Polynomial {

    private int n;
    private List<Integer> a;

    public Polynomial(int n, List<Integer> a) {
        if (a.size() != n + 1) {
            throw new IllegalArgumentException("Invalid Data");
        }
        this.n = n;
        this.a = a;
    }

    public int cal(double x) {
        int result = 0;
        for (int i = 0; i <= n; i++) {
            result += a.get(i) * Math.pow(x, i);
        }
        return result;
    }
}
