
import java.util.*;

class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        int l = 0;
        int r = 0;
        int count = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        Map<Character, Integer> mp = new HashMap<>();

        for (char ch : t.toCharArray()) {
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }

        while (r < s.length()) {
            char ch = s.charAt(r);

            if (mp.containsKey(ch) && mp.get(ch) > 0) {
                count++;
            }

            if (mp.containsKey(ch)) {
                mp.put(ch, mp.get(ch) - 1);
            }

            while (count == t.length()) {
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    start = l;
                }

                char leftChar = s.charAt(l);

                if (mp.containsKey(leftChar)) {
                    mp.put(leftChar, mp.get(leftChar) + 1);

                    if (mp.get(leftChar) > 0) {
                        count--;
                    }
                }

                l++;
            }

            r++;
        }

        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }
}
