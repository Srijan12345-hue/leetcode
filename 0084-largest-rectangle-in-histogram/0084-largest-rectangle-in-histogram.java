import java.util.*;

class Solution {

    List<Integer> findnsr(int[] arr, int n) {
        Stack<Integer> st = new Stack<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                ans.add(n);
            } else {
                ans.add(st.peek());
            }

            st.push(i);
        }

        Collections.reverse(ans);
        return ans;
    }

    List<Integer> findnsl(int[] arr, int n) {
        Stack<Integer> st = new Stack<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                ans.add(-1);
            } else {
                ans.add(st.peek());
            }

            st.push(i);
        }

        return ans;
    }

    public int largestRectangleArea(int[] heights) {
        int n = heights.length;

        List<Integer> nsl = findnsl(heights, n);
        List<Integer> nsr = findnsr(heights, n);

        int area = 0;

        for (int i = 0; i < n; i++) {
            int width = nsr.get(i) - nsl.get(i) - 1;
            area = Math.max(area, width * heights[i]);
        }

        return area;
    }
}