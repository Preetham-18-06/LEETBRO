class Solution {

    long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long l = 1;
        long r = 2_000_000_000L;

        while (l < r) {

            long mid = l + (r - l) / 2;

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;

            if (count >= n)
                r = mid;
            else
                l = mid + 1;
        }

        return (int) l;
    }
}