
class Solution {
    long ab;
    long bc;
    long ac;
    long abc;

    long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    long countuglynumber(long mid) {
        long count = mid / a + mid / b + mid / c;

        count -= mid / ab;
        count -= mid / bc;
        count -= mid / ac;

        count += mid / abc;

        return count;
    }

    int a, b, c;

    public int nthUglyNumber(int n, int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;

        ab = lcm(a, b);
        bc = lcm(b, c);
        ac = lcm(a, c);
        abc = lcm(ab, c);

        long l = 1;
        long r = 2_000_000_000L;
        long result = r;

        while (l <= r) {
            long mid = l + (r - l) / 2;

            if (countuglynumber(mid) >= n) {
                result = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return (int) result;
    }
}
