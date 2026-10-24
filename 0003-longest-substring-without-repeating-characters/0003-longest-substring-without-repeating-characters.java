
import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> mp = new HashMap<>();

        int left = 0;
        int les = 0;
        char[] arr = s.toCharArray();
        int n = arr.length;

        for (int right = 0; right < n; right++) {
            int idx = mp.getOrDefault(arr[right], -1);

            if (idx >= left) {
                left = idx + 1;
            }

            mp.put(arr[right], right);

            les = Math.max(les, right - left + 1);
        }

        return les;
    }
}
