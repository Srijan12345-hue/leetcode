import java.util.*;

class Solution {
    public int findKthLargest(int[] nums, int k) {

        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        for (int num : nums) {
            pq.add(num);
        }

        // Remove the largest element k - 1 times
        while (k > 1) {
            pq.poll();
            k--;
        }

        // Return the kth largest element
        return pq.poll();
    }
}