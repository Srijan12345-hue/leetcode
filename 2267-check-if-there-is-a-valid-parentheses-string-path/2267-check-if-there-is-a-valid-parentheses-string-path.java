import java.util.*;

class Solution {

    int m;
    int n;

    int[][][] t = new int[101][101][201];

    private boolean solve(int i, int j, int count, char[][] grid) {

        // Add current character
        count += (grid[i][j] == '(') ? 1 : -1;

        // Balance cannot be negative
        if (count < 0) {
            return false;
        }

        // Already calculated
        if (t[i][j][count] != -1) {
            return t[i][j][count] == 1;
        }

        // Destination
        if (i == m - 1 && j == n - 1) {

            if (count == 0) {
                t[i][j][count] = 1;
                return true;
            }

            t[i][j][count] = 0;
            return false;
        }

        // Down
        if (i + 1 < m) {

            if (solve(i + 1, j, count, grid)) {
                t[i][j][count] = 1;
                return true;
            }
        }

        // Right
        if (j + 1 < n) {

            if (solve(i, j + 1, count, grid)) {
                t[i][j][count] = 1;
                return true;
            }
        }

        // No valid path
        t[i][j][count] = 0;
        return false;
    }

    public boolean hasValidPath(char[][] grid) {

        m = grid.length;
        n = grid[0].length;

        // Path length must be even
        if ((m + n - 1) % 2 == 1) {
            return false;
        }

        // First character must be '('
        if (grid[0][0] == ')') {
            return false;
        }

        // Last character must be ')'
        if (grid[m - 1][n - 1] == '(') {
            return false;
        }

        // Initialize memoization array
        for (int i = 0; i < 101; i++) {
            for (int j = 0; j < 101; j++) {
                Arrays.fill(t[i][j], -1);
            }
        }

        return solve(0, 0, 0, grid);
    }
}