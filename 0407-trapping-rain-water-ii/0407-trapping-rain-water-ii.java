
import java.util.*;

class Solution {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length;
        int n = heightMap[0].length;

        // Min heap: {height, row, column}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])
        );

        boolean[][] visited = new boolean[m][n];

        // Add top and bottom boundaries
        for (int j = 0; j < n; j++) {
            pq.offer(new int[]{heightMap[0][j], 0, j});
            visited[0][j] = true;

            if (m > 1) {
                pq.offer(new int[]{heightMap[m - 1][j], m - 1, j});
                visited[m - 1][j] = true;
            }
        }

        // Add left and right boundaries
        for (int i = 1; i < m - 1; i++) {
            pq.offer(new int[]{heightMap[i][0], i, 0});
            visited[i][0] = true;

            if (n > 1) {
                pq.offer(new int[]{heightMap[i][n - 1], i, n - 1});
                visited[i][n - 1] = true;
            }
        }

        int water = 0;

        int[][] direction = {
            {0, -1},
            {0, 1},
            {1, 0},
            {-1, 0}
        };

        while (!pq.isEmpty()) {

            int[] num = pq.poll();

            int height = num[0];
            int i = num[1];
            int j = num[2];

            for (int[] dir : direction) {
                int k = i + dir[0];
                int l = j + dir[1];

                if (k >= 0 && k < m &&
                    l >= 0 && l < n &&
                    !visited[k][l]) {

                    visited[k][l] = true;

                    // Calculate trapped water
                    water += Math.max(0, height - heightMap[k][l]);

                    // Push the effective boundary height
                    pq.offer(new int[]{
                        Math.max(height, heightMap[k][l]),
                        k,
                        l
                    });
                }
            }
        }

        return water;
    }
}
