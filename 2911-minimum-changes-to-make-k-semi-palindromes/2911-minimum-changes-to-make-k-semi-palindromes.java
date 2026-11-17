
import java.util.*;

class Solution {
    int n;
    char[] st;
    int[][] dp;
    int[][] costdp;

    // Calculate minimum changes to make s[i...j] a semi-palindrome
    int getcost(int i, int j) {
        int len = j - i + 1;

        if (costdp[i][j] != -1) {
            return costdp[i][j];
        }

        int mincost = Integer.MAX_VALUE;

        // Try every valid divisor
        for (int d = 1; d < len; d++) {

            if (len % d != 0) {
                continue;
            }

            int cost = 0;

            // Check all d subsequences
            for (int g = 0; g < d; g++) {

                int l = i + g;
                int r = i + g + (len / d - 1) * d;

                // Check whether this subsequence is a palindrome
                while (l < r) {
                    if (st[l] != st[r]) {
                        cost++;
                    }

                    l += d;
                    r -= d;
                }
            }

            mincost = Math.min(mincost, cost);
        }

        return costdp[i][j] = mincost;
    }

    // Divide the string into exactly k semi-palindromes
    int solve(int start, int k) {

        if (k == 0) {
            return start == n ? 0 : Integer.MAX_VALUE;
        }

        if (n - start < 2 * k) {
            return Integer.MAX_VALUE;
        }

        if (dp[start][k] != -1) {
            return dp[start][k];
        }

        int result = Integer.MAX_VALUE;

        // Leave at least 2 characters for every remaining part
        for (int end = start + 1; end <= n - 2 * (k - 1) - 1; end++) {

            int currentCost = getcost(start, end);
            int remainingCost = solve(end + 1, k - 1);

            if (remainingCost == Integer.MAX_VALUE) {
                continue;
            }

            result = Math.min(result, currentCost + remainingCost);
        }

        return dp[start][k] = result;
    }

    public int minimumChanges(String s, int k) {

        n = s.length();
        st = s.toCharArray();

        dp = new int[n + 1][k + 1];
        costdp = new int[n + 1][n + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        for (int[] row : costdp) {
            Arrays.fill(row, -1);
        }

        return solve(0, k);
    }
}
