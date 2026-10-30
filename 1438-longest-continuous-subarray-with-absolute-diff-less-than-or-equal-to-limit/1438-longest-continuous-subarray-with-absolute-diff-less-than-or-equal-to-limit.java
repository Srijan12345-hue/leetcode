
import java.util.*;

class Solution {
    public int longestSubarray(int[] nums, int limit) {

        PriorityQueue<int[]> pq1 = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        ); // Min heap

        PriorityQueue<int[]> pq2 = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[0], a[0])
        ); // Max heap

        int n = nums.length;
        int len = 0;
        int i = 0;

        for (int j = 0; j < n; j++) {

            pq1.offer(new int[]{nums[j], j});
            pq2.offer(new int[]{nums[j], j});

            // Remove elements outside the current window
            while (!pq1.isEmpty() && pq1.peek()[1] < i) {
                pq1.poll();
            }

            while (!pq2.isEmpty() && pq2.peek()[1] < i) {
                pq2.poll();
            }

            int max = pq2.peek()[0];
            int min = pq1.peek()[0];

            while ((long) max - min > limit) {

                i++;

                while (!pq1.isEmpty() && pq1.peek()[1] < i) {
                    pq1.poll();
                }

                while (!pq2.isEmpty() && pq2.peek()[1] < i) {
                    pq2.poll();
                }

                max = pq2.peek()[0];
                min = pq1.peek()[0];
            }

            len = Math.max(len, j - i + 1);
        }

        return len;
    }
}
