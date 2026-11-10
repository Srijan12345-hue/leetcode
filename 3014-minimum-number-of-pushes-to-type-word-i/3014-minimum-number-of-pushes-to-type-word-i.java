
import java.util.*;

class Solution {
    public int minimumPushes(String word) {
        int[] freq = new int[26];

        for (char ch : word.toCharArray()) {
            freq[ch - 'a']=1;
        }

        Arrays.sort(freq);

        int result = 0;
        int position = 0;

        for (int i = 25; i >= 0; i--) {
            if (freq[i] > 0) {
                int pushes = (position / 8) + 1;
                result += freq[i] * pushes;
                position++;
            }
        }

        return result;
    }
}