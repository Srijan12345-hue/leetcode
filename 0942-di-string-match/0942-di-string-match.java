
class Solution {
    public int[] diStringMatch(String s) {

        int n = s.length();
        int[] result = new int[n + 1];

        Stack<Integer> st = new Stack<>();

        int index = 0;

        for (int i = 0; i <= n; i++) {

            st.push(i);

            if (i == n || s.charAt(i) == 'I') {

                while (!st.isEmpty()) {
                    result[index++] = st.pop();
                }
            }
        }

        return result;
    }
}