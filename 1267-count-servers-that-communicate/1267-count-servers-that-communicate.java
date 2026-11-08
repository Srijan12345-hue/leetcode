
class Solution {
    public int countServers(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[] countserverrow = new int[m];
        int[] countservercol = new int[n];

        // Store the column of the server if a row has exactly one server
        int[] rowSingleServerCol = new int[m];
        Arrays.fill(rowSingleServerCol, -1);

        int resultserver = 0;

        // First pass: count servers in rows and columns
        for (int row = 0; row < m; row++) {

            int countrowserver = 0;

            for (int col = 0; col < n; col++) {

                if (grid[row][col] == 1) {

                    countrowserver++;
                    countserverrow[row]++;
                    countservercol[col]++;

                    rowSingleServerCol[row] = col;
                }
            }

            // If row has more than one server,
            // all servers in that row communicate
            if (countrowserver > 1) {
                resultserver += countrowserver;
                rowSingleServerCol[row] = -1;
            }
        }

        // Second pass: check remaining single-server rows
        for (int row = 0; row < m; row++) {

            if (rowSingleServerCol[row] != -1) {

                int col = rowSingleServerCol[row];

                if (countservercol[col] > 1) {
                    resultserver++;
                }
            }
        }

        return resultserver;
    }
}
