
class Solution {
    // int [] dp;

    // int solve(int i, int n, int[] arr) {

    //     if (i == n) {
    //         return 0;
    //     }
    //     if(dp[i] != -1){
    //         return dp[i];
    //     }

    //     int cost = Integer.MAX_VALUE;

    //     for (int jump = 1; jump <= 3; jump++) {

    //         int j = i + jump;

    //         if (j <= n) {

    //             int currCost = arr[j - 1]
    //                     + jump * jump
    //                     + solve(j, n, arr);

    //             cost = Math.min(cost, currCost);
    //         }
    //     }

    //     return dp[i]=cost;
    // }

 
    public int climbStairs(int n, int[] costs) {

        int[] dp = new int[n + 1];

        // Destination has zero additional cost
        dp[n] = 0;

        // Traverse backwards
        for (int i = n - 1; i >= 0; i--) {

            dp[i] = Integer.MAX_VALUE;

            for (int jump = 1; jump <= 3; jump++) {

                int j = i + jump;

                if (j <= n) {

                    int cost = costs[j - 1]
                            + jump * jump
                            + dp[j];

                    dp[i] = Math.min(dp[i], cost);
                }
            }
        }

        return dp[0];
    }
}

