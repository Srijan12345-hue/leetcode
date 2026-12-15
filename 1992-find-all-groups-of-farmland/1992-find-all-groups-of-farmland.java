class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (land[i][j] == 0)
                    continue;

                // Find last column
                int c1 = j;
                while (c1 < n && land[i][c1] == 1) {
                    c1++;
                }

                // Find last row
                int r1 = i;
                while (r1 < m && land[r1][j] == 1) {
                    r1++;
                }

                r1--;
                c1--;

                // Store answer
                ans.add(Arrays.asList(i, j, r1, c1));

                // Mark visited
                for (int r = i; r <= r1; r++) {
                    for (int c = j; c <= c1; c++) {
                        land[r][c] = 0;
                    }
                }
            }
        }

        int[][] res = new int[ans.size()][4];

        for (int i = 0; i < ans.size(); i++) {
            for (int j = 0; j < 4; j++) {
                res[i][j] = ans.get(i).get(j);
            }
        }

        return res;
    }
}