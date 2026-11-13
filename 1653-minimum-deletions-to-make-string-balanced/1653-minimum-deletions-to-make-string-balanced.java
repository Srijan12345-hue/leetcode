class Solution {
    public int minimumDeletions(String s) {

        int n = s.length();
        int counta = 0;

        // Count total number of a's
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'a') {
                counta++;
            }
        }

        int ans = counta;
        int countb = 0;

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == 'a') {
                counta--;
            } else {
                countb++;
            }

            ans = Math.min(ans, countb + counta);
        }

        return ans;
    }
}