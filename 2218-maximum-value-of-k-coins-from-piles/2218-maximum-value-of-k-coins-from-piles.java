
import java.util.*;

class Solution {

    

    // int solve(int i, List<List<Integer>> piles, int k) {

    //     if (i == piles.size() || k == 0) {
    //         return 0;
    //     }

    //     if (dp[i][k] != -1) {
    //         return dp[i][k];
    //     }

    //     // Option 1: Don't take any coin from this pile
    //     int notTake = solve(i + 1, piles, k);

    //     // Option 2: Take coins from the current pile
    //     int take = 0;
    //     int sum = 0;

    //     List<Integer> curr = piles.get(i);

    //     for (int j = 0; j < Math.min(k, curr.size()); j++) {

    //         sum += curr.get(j);

    //         take = Math.max(
    //             take,
    //             sum + solve(i + 1, piles, k - (j + 1))
    //         );
    //     }

    //     return dp[i][k] = Math.max(take, notTake);
    // }

    

public int maxValueOfCoins(List<List<Integer>> piles, int k) {

    int n = piles.size();

    int[][] dp = new int[n + 1][k + 1];

    for (int i = n - 1; i >= 0; i--) {

        for (int j = 0; j <= k; j++) {

            int nottake = dp[i + 1][j];

            int take = 0;
            int sum = 0;

            List<Integer> curr = piles.get(i);

            for (int x = 0; x < Math.min(curr.size(), j); x++) {

                sum += curr.get(x);

                take = Math.max(
                    take,
                    sum + dp[i + 1][j - (x + 1)]
                );
            }

            dp[i][j] = Math.max(take, nottake);
        }
    }

    return dp[0][k];
}
}
