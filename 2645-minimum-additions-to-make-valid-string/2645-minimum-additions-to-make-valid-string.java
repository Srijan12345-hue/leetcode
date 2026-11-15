
class Solution {
    public int addMinimum(String word) {

        int n = word.length();
        int i = 0;
        int ans = 0;
        char check = 'a';

        while (i < n) {

            if (check == word.charAt(i)) {
                i++;
            } else {
                ans++;
            }

            check++;

            if (check > 'c') {
                check = 'a';
            }
        }

        // Complete the last abc group
        if (check == 'b') {
            ans += 2;
        } else if (check == 'c') {
            ans++;
        }

        return ans;
    }
}