
class Solution {

    int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }

    public int maxLength(int[] nums) {

        int n = nums.length;
        int maxlength = 0;

        for (int i = 0; i < n; i++) {

            long product = 1;
            int g = 0;
            int l = 1;

            for (int j = i; j < n; j++) {

                product *= nums[j];

                g = gcd(g, nums[j]);
                l = lcm(l, nums[j]);

                if (product == (long) g * l) {
                    maxlength = Math.max(
                        maxlength, j - i + 1
                    );
                }

                if (product > 25200) break;
            }
        }

        return maxlength;
    }
}