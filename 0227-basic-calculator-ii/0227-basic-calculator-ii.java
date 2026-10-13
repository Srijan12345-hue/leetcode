
import java.util.*;

class Solution {
    public int calculate(String s) {
        Stack<Integer> st = new Stack<>();
        int n = s.length();
        int number = 0;
        char sign = '+';

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                number = number * 10 + (c - '0');
            }

            if ((!Character.isDigit(c) && c != ' ') || i == n - 1) {

                if (sign == '+') {
                    st.push(number);
                } else if (sign == '-') {
                    st.push(-number);
                } else if (sign == '*') {
                    st.push(st.pop() * number);
                } else if (sign == '/') {
                    st.push(st.pop() / number);
                }

                sign = c;
                number = 0;
            }
        }

        int result = 0;
        while (!st.isEmpty()) {
            result += st.pop();
        }

        return result;
    }
}
