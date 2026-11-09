
import java.util.*;

class Solution {
    public int findMaximizedCapital(int k, int w,
                                    int[] profits, int[] capital) {

        int n = profits.length;

        // Step 1: Store capital and profit
        int[][] cap = new int[n][2];

        for (int i = 0; i < n; i++) {
            cap[i][0] = capital[i];
            cap[i][1] = profits[i];
        }

        // Step 2: Sort by capital ascending
        Arrays.sort(cap, (a, b) ->
            Integer.compare(a[0], b[0])
        );

        // Step 3: Create Max Heap
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        int i = 0;

        // Step 4: Select at most k projects
        for (int j = 0; j < k; j++) {

            // Add all affordable projects
            while (i < n && cap[i][0] <= w) {
                pq.offer(cap[i][1]);
                i++;
            }

            // No project can be selected
            if (pq.isEmpty()) {
                break;
            }

            // Select maximum profit
            int pro = pq.poll();

            // Update available capital
            w += pro;
        }

        return w;
    }
}
