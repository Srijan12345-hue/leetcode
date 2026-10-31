import java.util.*;

class Solution {

    int left = 0;
    int up = 1;

    int m, n;
    int mod = 1000000007;

    private int solve(int[][] grid, int i, int j,
                      int comefrom, int[][][] t) {

        if (i >= m || j >= n) {
            return 0;
        }

        if (i == m - 1 && j == n - 1) {
            return 1;
        }

        if (t[i][j][comefrom] != -1) {
            return t[i][j][comefrom];
        }

        int totalcount = 0;

        if (grid[i][j] == 1) {

            if (comefrom == left) {
                totalcount = solve(grid, i + 1, j, up, t);
            } else {
                totalcount = solve(grid, i, j + 1, left, t);
            }

        } else {

            totalcount += solve(grid, i, j + 1, left, t);
            totalcount %= mod;

            totalcount += solve(grid, i + 1, j, up, t);
            totalcount %= mod;
        }

        return t[i][j][comefrom] = totalcount;
    }

    public int uniquePaths(int[][] grid) {

        m = grid.length;
        n = grid[0].length;

        int[][][] t = new int[m][n][2];

        for (int[][] row : t) {
            for (int[] cell : row) {
                Arrays.fill(cell, -1);
            }
        }

        return solve(grid, 0, 0, left, t);
    }
}