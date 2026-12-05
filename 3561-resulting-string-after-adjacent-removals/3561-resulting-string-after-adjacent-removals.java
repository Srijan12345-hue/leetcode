
class Solution {
    public String resultingString(String s) {

        int n = s.length();
        char[] ch = s.toCharArray();

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            if (!st.isEmpty() &&
                (Math.abs(st.peek() - ch[i]) == 1 ||
                 Math.abs(st.peek() - ch[i]) == 25)) {

                st.pop();
            }
            else {
                st.push(ch[i]);
            }
        }

        StringBuilder ans = new StringBuilder();

        for (char c : st) {
            ans.append(c);
        }

        return ans.toString();
    }
}
