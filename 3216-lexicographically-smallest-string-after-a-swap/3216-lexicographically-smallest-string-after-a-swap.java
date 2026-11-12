class Solution {
    public String getSmallestString(String s) {

        int n = s.length();
        char[] ch = s.toCharArray();

        for (int i = 1; i < n; i++) {

            if (ch[i - 1] > ch[i] &&
                (ch[i - 1] - '0') % 2 == (ch[i] - '0') % 2) {

                char temp = ch[i - 1];
                ch[i - 1] = ch[i];
                ch[i] = temp;

                break;
            }
        }

        return new String(ch);
    }
}