
import java.util.*;

class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> que = new LinkedList<>();

        int[][] dt = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        int freshCount = 0;

        // Add all rotten oranges and count fresh oranges
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    que.offer(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    freshCount++;
                }
            }
        }

        if (freshCount == 0) {
            return 0;
        }

        int min = 0;

        // BFS: process all rotten oranges at the current minute
        while (!que.isEmpty()) {
            int size = que.size();
            boolean rotted = false;

            for (int k = 0; k < size; k++) {
                int[] curr = que.poll();

                int i = curr[0];
                int j = curr[1];

                for (int[] dir : dt) {
                    int ni = i + dir[0];
                    int nj = j + dir[1];

                    if (ni >= 0 && ni < n &&
                        nj >= 0 && nj < m &&
                        grid[ni][nj] == 1) {

                        grid[ni][nj] = 2;
                        que.offer(new int[]{ni, nj});
                        freshCount--;
                        rotted = true;
                    }
                }
            }

            if (rotted) {
                min++;
            }
        }

        return freshCount == 0 ? min : -1;
    }
}
