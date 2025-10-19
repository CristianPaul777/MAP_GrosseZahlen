public class GrosseZahlen {

    public int[] addieren(int[] a, int[] b) {
        int[] sum = new int[a.length + 1];
        int carry = 0;
        for (int i = a.length - 1; i >= 0; i--) {
            int s = a[i] + b[i] + carry;
            sum[i + 1] = s % 10;
            carry = s / 10;
        }
        sum[0] = carry;
        return sum;
    }

    public int[] subtrahieren(int[] a, int[] b) {
        int[] diff = new int[a.length];
        int borrow = 0;
        for (int i = a.length - 1; i >= 0; i--) {
            int d = a[i] - b[i] - borrow;
            if (d < 0) {
                d += 10;
                borrow = 1;
            } else borrow = 0;
            diff[i] = d;
        }
        return diff;
    }

    public int[] multiplizieren(int[] a, int b) {
        int[] prod = new int[a.length + 1];
        int carry = 0;
        for (int i = a.length - 1; i >= 0; i--) {
            int p = a[i] * b + carry;
            prod[i + 1] = p % 10;
            carry = p / 10;
        }
        prod[0] = carry;
        return prod;
    }

}