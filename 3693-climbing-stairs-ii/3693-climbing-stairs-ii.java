
class Solution {
    int [] dp;

    int solve(int i, int n, int[] arr) {

        if (i == n) {
            return 0;
        }
        if(dp[i] != -1){
            return dp[i];
        }

        int cost = Integer.MAX_VALUE;

        for (int jump = 1; jump <= 3; jump++) {

            int j = i + jump;

            if (j <= n) {

                int currCost = arr[j - 1]
                        + jump * jump
                        + solve(j, n, arr);

                cost = Math.min(cost, currCost);
            }
        }

        return dp[i]=cost;
    }

    public int climbStairs(int n, int[] costs) {
        dp= new int[n +1];
        Arrays.fill(dp, -1);
        return solve(0, n, costs);
    }
}
