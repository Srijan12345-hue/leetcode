
import java.util.*;

class Solution {
    public String reorganizeString(String s) {
        int n = s.length();

        int[] arr = new int[26];
        char[] result = new char[n];

        int maxlen = 0;
        char maxoccur = '#';

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            arr[ch - 'a']++;

            if (arr[ch - 'a'] > (n + 1) / 2) {
                return "";
            }

            if (arr[ch - 'a'] > maxlen) {
                maxlen = arr[ch - 'a'];
                maxoccur = ch;
            }
        }

        // Place the most frequent character at even indices
        int j = 0;
        int count = maxlen;

        while (count > 0) {
            result[j] = maxoccur;
            j += 2;
            count--;
        }

        arr[maxoccur - 'a'] = 0;

        // Place remaining characters
        for (char ch = 'a'; ch <= 'z'; ch++) {
            while (arr[ch - 'a'] > 0) {
                if (j >= n) {
                    j = 1;
                }

                result[j] = ch;
                j += 2;
                arr[ch - 'a']--;
            }
        }

        return new String(result);
    }
}
