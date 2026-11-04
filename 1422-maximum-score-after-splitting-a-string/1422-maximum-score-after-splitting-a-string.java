class Solution {
    public int maxScore(String s) {
        int n = s.length();
        int max = Integer.MIN_VALUE;

        int total_ones = 0;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                total_ones++;
            }
        }

        int zero = 0;
        int one = 0;

        for (int i = 0; i <= n - 2; i++) {

            if (s.charAt(i) == '0') {
                zero++;
            } else {
                one++;
            }

            int rightones = total_ones - one;

            max = Math.max(max, zero + rightones);
        }

        return max;
    }
}