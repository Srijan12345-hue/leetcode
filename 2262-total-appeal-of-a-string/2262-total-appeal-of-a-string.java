class Solution {
    public long appealSum(String s) {
        // first we calculalate the length of the string
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);
        char[] ch = s.toCharArray();
        long result = 0;
        for (int i = 0; i < n; i++) {
            int c = ch[i] -'a';
            int lastidx = last[c];
            result += (long)(i - lastidx) * (n - i);
            last[c] = i;

        }
        return result;
    }
}