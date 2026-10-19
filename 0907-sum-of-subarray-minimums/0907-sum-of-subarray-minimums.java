import java.util.*;

class Solution {
    static final long MOD = 1_000_000_007L;

    List<Integer> findNSE(int[] arr, int n) {
        List<Integer> ans = new ArrayList<>();
        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            ans.add(st.isEmpty() ? n : st.peek());
            st.push(i);
        }

        Collections.reverse(ans);
        return ans;
    }

    List<Integer> findPSEE(int[] arr, int n) {
        List<Integer> ans = new ArrayList<>();
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            ans.add(st.isEmpty() ? -1 : st.peek());
            st.push(i);
        }

        return ans;
    }

    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;

        List<Integer> nse = findNSE(arr, n);
        List<Integer> psee = findPSEE(arr, n);

        long total = 0;

        for (int i = 0; i < n; i++) {
            long left = i - psee.get(i);
            long right = nse.get(i) - i;

            long contribution = (left * right % MOD) * arr[i] % MOD;
            total = (total + contribution) % MOD;
        }

        return (int) total;
    }
}