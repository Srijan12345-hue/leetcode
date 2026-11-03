import java.util.*;

class Solution {
    public int[] finalPrices(int[] prices) {
        int n = prices.length;

        Stack<Integer> st = new Stack<>();
        int[] result = prices.clone();

        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() && prices[st.peek()] >= prices[i]) {

                int index = st.pop();

                result[index] = prices[index] - prices[i];
            }

            st.push(i);
        }

        return result;
    }
}