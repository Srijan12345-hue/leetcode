class Solution {
    public double myPow(double x, int n) {
        long exp = n;

        if (exp < 0) {
            exp = -exp;
        }

        double ans = 1.0;

        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                ans *= x;
            }

            x *= x;
            exp >>= 1;
        }

        if (n < 0) {
            ans = 1.0 / ans;
        }

        return ans;
    }
}