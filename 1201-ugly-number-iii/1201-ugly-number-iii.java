class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;

        long ab = lcmCap(A, B, Long.MAX_VALUE);
        long ac = lcmCap(A, C, Long.MAX_VALUE);
        long bc = lcmCap(B, C, Long.MAX_VALUE);

        long left = 1;
        long right = (long) Math.min(a, Math.min(b, c)) * n;

        while (left < right) {
            long mid = left + (right - left) / 2;

            long abc = lcmCap(lcmCap(A, B, mid), C, mid);

            long count = mid / A
                       + mid / B
                       + mid / C
                       - mid / ab
                       - mid / ac
                       - mid / bc
                       + mid / abc;

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcmCap(long a, long b, long cap) {
        long g = gcd(a, b);
        a /= g;

        if (a > cap / b) {
            return cap + 1;
        }

        return a * b;
    }
}