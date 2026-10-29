
import java.util.*;

class Solution {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;

        long[][] arr = new long[n][2];

        // Store nums1[i] and nums2[i] together
        for (int i = 0; i < n; i++) {
            arr[i][0] = nums1[i];
            arr[i][1] = nums2[i];
        }

        // Sort by nums2 in descending order
        Arrays.sort(arr, (a, b) -> Long.compare(b[1], a[1]));

        // Min-heap to keep the largest k nums1 values
        PriorityQueue<Long> pq = new PriorityQueue<>();

        long ksum = 0;
        long result = 0;

        for (int i = 0; i < n; i++) {
            pq.offer(arr[i][0]);
            ksum += arr[i][0];

            // Maintain exactly k elements
            if (pq.size() > k) {
                ksum -= pq.poll();
            }

            // Calculate score when we have k elements
            if (pq.size() == k) {
                result = Math.max(result, ksum * arr[i][1]);
            }
        }

        return result;
    }
}
