import java.util.*;
class Solution {
    public String smallestSubsequence(String s) {
        

        int n = s.length();

        StringBuilder ans = new StringBuilder();

        boolean[] take = new boolean[26];

        int[] last = new int[26];

        // Store the last occurrence of each character
        for (int i = 0; i < n; i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        for (int i = 0; i < n; i++) {

            char c = s.charAt(i);
            int idx = c - 'a';

            if (take[idx]) {
                continue;
            }

            while (ans.length() > 0 &&
                   ans.charAt(ans.length() - 1) > c &&
                   last[ans.charAt(ans.length() - 1) - 'a'] > i) {

                char removed = ans.charAt(ans.length() - 1);

                ans.deleteCharAt(ans.length() - 1);

                take[removed - 'a'] = false;
            }

            ans.append(c);
            take[idx] = true;
        }

        return ans.toString();
    
    }
}