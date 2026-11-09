
import java.util.*;

class Solution {
    public int maxPerformance(int n, int[] speed,
                              int[] efficiency, int k) {

        long mod = 1000000007;

        // Store efficiency and speed
        int[][] engineers = new int[n][2];

        for (int i = 0; i < n; i++) {
            engineers[i][0] = efficiency[i];
            engineers[i][1] = speed[i];
        }

        // Sort by efficiency in descending order
        Arrays.sort(engineers, (a, b) ->
            Integer.compare(b[0], a[0])
        );

        // Min Heap
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        long sum = 0;
        long maxperformance = 0;

        // Traverse engineers
        for (int i = 0; i < n; i++) {

            int eff = engineers[i][0];
            int spd = engineers[i][1];

            // Add current speed
            pq.offer(spd);
            sum += spd;

            // Maintain at most k engineers
            if (pq.size() > k) {
                int sp = pq.poll();
                sum -= sp;
            }

            // Calculate performance
            long performance = sum * eff;

            maxperformance = Math.max(
                maxperformance, performance
            );
        }

        return (int)(maxperformance % mod);
    }
}
