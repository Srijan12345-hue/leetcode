class Solution {

    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int ans = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {

                if (grid[i][j] == 0) continue;

                if (grid[i-1][j] == 1 &&
                    grid[i-1][j-1] == 1 &&
                    grid[i-1][j+1] == 1) {

                    dp[i][j] = 1 + Math.min(dp[i-1][j],
                                   Math.min(dp[i-1][j-1], dp[i-1][j+1]));

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }

    private void reverse(int[][] grid) {
        int top = 0, bottom = grid.length - 1;

        while (top < bottom) {
            int[] temp = grid[top];
            grid[top] = grid[bottom];
            grid[bottom] = temp;
            top++;
            bottom--;
        }
    }

    public int countPyramids(int[][] grid) {
        int ans = count(grid);
        reverse(grid);
        ans += count(grid);
        return ans;
    }
}