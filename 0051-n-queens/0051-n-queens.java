class Solution {

    void solve(
        int col,
        char[][] board,
        List<List<String>> ans,
        int[] leftcol,
        int[] upperdiagonal,
        int[] lowerdiagonal,
        int n
    ) {

        // All columns are filled
        if (col == n) {

            List<String> curr = new ArrayList<>();

            for (int row = 0; row < n; row++) {
                curr.add(new String(board[row]));
            }

            ans.add(curr);
            return;
        }

        // Try every row in this column
        for (int row = 0; row < n; row++) {

            int upper = row + col;
            int lower = n - 1 + col - row;

            // Can we place queen?
            if (leftcol[row] == 0 &&
                upperdiagonal[upper] == 0 &&
                lowerdiagonal[lower] == 0) {

                // Place queen
                board[row][col] = 'Q';

                leftcol[row] = 1;
                upperdiagonal[upper] = 1;
                lowerdiagonal[lower] = 1;

                // Go to next column
                solve(
                    col + 1,
                    board,
                    ans,
                    leftcol,
                    upperdiagonal,
                    lowerdiagonal,
                    n
                );

                // Backtrack
                board[row][col] = '.';

                leftcol[row] = 0;
                upperdiagonal[upper] = 0;
                lowerdiagonal[lower] = 0;
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {

        List<List<String>> ans = new ArrayList<>();

        char[][] board = new char[n][n];

        // Initially empty board
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        int[] leftcol = new int[n];

        int[] upperdiagonal = new int[2 * n - 1];

        int[] lowerdiagonal = new int[2 * n - 1];

        solve(
            0,
            board,
            ans,
            leftcol,
            upperdiagonal,
            lowerdiagonal,
            n
        );

        return ans;
    }
}