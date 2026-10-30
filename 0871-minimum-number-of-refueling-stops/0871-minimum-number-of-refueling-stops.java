
import java.util.*;

class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {

        int n = stations.length;

        // Add target as the final station
        int[][] station = new int[n + 1][2];

        for (int i = 0; i < n; i++) {
            station[i][0] = stations[i][0];
            station[i][1] = stations[i][1];
        }

        station[n][0] = target;
        station[n][1] = 0;

        // Max heap to store available fuel
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        int count = 0;

        for (int i = 0; i <= n; i++) {

            // Refuel until we can reach the next station
            while (startFuel < station[i][0] && !pq.isEmpty()) {
                startFuel += pq.poll();
                count++;
            }

            // Cannot reach the next station
            if (startFuel < station[i][0]) {
                return -1;
            }

            // Store fuel from the current station
            pq.offer(station[i][1]);
        }

        return count;
    }
}
