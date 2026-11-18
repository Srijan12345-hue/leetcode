class Solution {
    int n;
    int k;
    int[] presum;
    int[][] dp;

    int getCost(int i, int j) {
        return presum[j + 1] - presum[i];
    }

    int solve(int i, int j) {
        // Only one stone: no merging cost
        if (i == j) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int minCost = Integer.MAX_VALUE;

        // Merge the interval into smaller groups
        for (int mid = i; mid < j; mid += k - 1) {
            int left = solve(i, mid);
            int right = solve(mid + 1, j);

            minCost = Math.min(minCost, left + right);
        }

        // If this interval can be merged into exactly one pile,
        // add the cost of merging all stones in this interval.
        if ((j - i) % (k - 1) == 0) {
            minCost += getCost(i, j);
        }

        return dp[i][j] = minCost;
    }

    public int mergeStones(int[] stones, int k) {
        n = stones.length;
        this.k = k;

        // Impossible to merge all stones into one pile
        if ((n - 1) % (k - 1) != 0) {
            return -1;
        }

        presum = new int[n + 1];

        for (int i = 0; i < n; i++) {
            presum[i + 1] = presum[i] + stones[i];
        }

        dp = new int[n][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(0, n - 1);
    }
}