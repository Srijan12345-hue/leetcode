class Solution {
    public boolean checkValidString(String s) {

        int n = s.length();

        boolean[][] dp = new boolean[n + 1][n + 1];

        // Base condition
        dp[n][0] = true;

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {

            for (int j = 0; j <= n; j++) {

                if (s.charAt(i) == '(') {

                    if (j + 1 <= n) {
                        dp[i][j] = dp[i + 1][j + 1];
                    }

                } else if (s.charAt(i) == ')') {

                    if (j > 0) {
                        dp[i][j] = dp[i + 1][j - 1];
                    }

                } else {

                    // * means (
                    if (j + 1 <= n) {
                        dp[i][j] |= dp[i + 1][j + 1];
                    }

                    // * means empty
                    dp[i][j] |= dp[i + 1][j];

                    // * means )
                    if (j > 0) {
                        dp[i][j] |= dp[i + 1][j - 1];
                    }
                }
            }
        }

        return dp[0][0];
    }
}