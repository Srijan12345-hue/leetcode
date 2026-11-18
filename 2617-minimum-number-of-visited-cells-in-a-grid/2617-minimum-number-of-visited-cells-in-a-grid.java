import java.util.*;

class Solution {

    static class Node {
        int dist;
        int reach;

        Node(int dist, int reach) {
            this.dist = dist;
            this.reach = reach;
        }
    }

    public int minimumVisitedCells(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        PriorityQueue<Node>[] rowPQ = new PriorityQueue[m];
        PriorityQueue<Node>[] colPQ = new PriorityQueue[n];

        // Min heap based on distance
        for (int i = 0; i < m; i++) {
            rowPQ[i] = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.dist, b.dist)
            );
        }

        for (int j = 0; j < n; j++) {
            colPQ[j] = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.dist, b.dist)
            );
        }

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                // Remove cells that cannot reach current column
                while (!rowPQ[i].isEmpty() &&
                       rowPQ[i].peek().reach < j) {
                    rowPQ[i].poll();
                }

                // Remove cells that cannot reach current row
                while (!colPQ[j].isEmpty() &&
                       colPQ[j].peek().reach < i) {
                    colPQ[j].poll();
                }

                int dist = Integer.MAX_VALUE;

                // Starting cell
                if (i == 0 && j == 0) {
                    dist = 1;
                }

                // Reach from left
                if (!rowPQ[i].isEmpty()) {
                    dist = Math.min(
                        dist,
                        rowPQ[i].peek().dist + 1
                    );
                }

                // Reach from above
                if (!colPQ[j].isEmpty()) {
                    dist = Math.min(
                        dist,
                        colPQ[j].peek().dist + 1
                    );
                }

                // Unreachable cell
                if (dist == Integer.MAX_VALUE) {
                    continue;
                }

                // Destination
                if (i == m - 1 && j == n - 1) {
                    return dist;
                }

                int jump = grid[i][j];

                // Store this cell in its row heap
                rowPQ[i].offer(
                    new Node(dist, j + jump)
                );

                // Store this cell in its column heap
                colPQ[j].offer(
                    new Node(dist, i + jump)
                );
            }
        }

        return -1;
    }
}