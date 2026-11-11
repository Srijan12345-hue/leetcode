
import java.util.*;

class Solution {

    int[][] dp;

    int solve(int i, List<List<Integer>> piles, int k) {

        if (i == piles.size() || k == 0) {
            return 0;
        }

        if (dp[i][k] != -1) {
            return dp[i][k];
        }

        // Option 1: Don't take any coin from this pile
        int notTake = solve(i + 1, piles, k);

        // Option 2: Take coins from the current pile
        int take = 0;
        int sum = 0;

        List<Integer> curr = piles.get(i);

        for (int j = 0; j < Math.min(k, curr.size()); j++) {

            sum += curr.get(j);

            take = Math.max(
                take,
                sum + solve(i + 1, piles, k - (j + 1))
            );
        }

        return dp[i][k] = Math.max(take, notTake);
    }

    public int maxValueOfCoins(List<List<Integer>> piles, int k) {

        int n = piles.size();

        dp = new int[n + 1][k + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(0, piles, k);
    }
}
