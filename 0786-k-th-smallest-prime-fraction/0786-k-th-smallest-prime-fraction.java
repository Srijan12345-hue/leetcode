
import java.util.*;

class Solution {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        int n = arr.length;

        // Store {numerator index, denominator index}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(
                arr[a[0]] * arr[b[1]],
                arr[b[0]] * arr[a[1]]
            )
        );

        // Initially, add arr[i] / arr[n - 1]
        for (int i = 0; i < n - 1; i++) {
            pq.offer(new int[]{i, n - 1});
        }

        // Remove the smallest fraction k - 1 times
        while (k > 1) {
            int[] curr = pq.poll();

            int i = curr[0];
            int j = curr[1];

            // Try the next smaller denominator
            if (j - 1 > i) {
                pq.offer(new int[]{i, j - 1});
            }

            k--;
        }

        int[] ans = pq.poll();

        return new int[]{arr[ans[0]], arr[ans[1]]};
    }
}
