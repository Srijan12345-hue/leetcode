class Solution {
    int[][] dp= new int[101][101];
    boolean solve(String s, int ind, int open, int n) {

        // If open becomes negative, invalid
        if (open < 0) {
            return false;
        }

        // End of string
        if (ind == n) {
            return open == 0;
        }
        if(dp[ind][open] != -1)
        {
            return dp[ind][open]==1 ? true : false;
        }

        boolean isValid = false;

        if (s.charAt(ind) == '(') {

            isValid = isValid || solve(s, ind + 1, open + 1, n);

        } 
        else if (s.charAt(ind) == ')') {

            if (open > 0) {
                isValid = isValid || solve(s, ind + 1, open - 1, n);
            }

        } 
        else { // '*'

            // '*' = '('
            isValid = isValid || solve(s, ind + 1, open + 1, n);

            // '*' = empty
            isValid = isValid || solve(s, ind + 1, open, n);

            // '*' = ')'
            if (open > 0) {
                isValid = isValid || solve(s, ind + 1, open - 1, n);
            }
        }

        dp[ind][open] = isValid ? 1 : 0;
        return isValid;
    }

    public boolean checkValidString(String s) {
        int n = s.length();
        for (int i = 0; i < dp.length; i++) {
    Arrays.fill(dp[i], -1);
}
        return solve(s, 0, 0, n);
    }
}