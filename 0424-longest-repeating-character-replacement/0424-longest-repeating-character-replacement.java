
class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];

        int l = 0;
        int r = 0;

        int maxFreq = 0;
        int maxLen = 0;

        while (r < n) {
            char ch = s.charAt(r);

            freq[ch - 'A']++;

            // Maximum frequency of a character
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            int windowLen = r - l + 1;
            int changes = windowLen - maxFreq;

            if (changes > k) {
                freq[s.charAt(l) - 'A']--;
                l++;
            }

            // Maximum valid window length
            maxLen = Math.max(maxLen, r - l + 1);

            r++;
        }

        return maxLen;
    }
}
