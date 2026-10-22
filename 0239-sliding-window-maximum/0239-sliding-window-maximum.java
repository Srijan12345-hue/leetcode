
import java.util.*;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;

        Deque<Integer> deq = new ArrayDeque<>();
        int[] ans = new int[n - k + 1];
        int idx = 0;

        for (int i = 0; i < n; i++) {

            // Remove indices outside the current window
            while (!deq.isEmpty() && deq.peekFirst() <= i - k) {
                deq.pollFirst();
            }

            // Remove smaller elements from the back
            while (!deq.isEmpty() && nums[deq.peekLast()] <= nums[i]) {
                deq.pollLast();
            }

            // Add the current index
            deq.offerLast(i);

            // Record the maximum once the window is full
            if (i >= k - 1) {
                ans[idx++] = nums[deq.peekFirst()];
            }
        }

        return ans;
    }
}
