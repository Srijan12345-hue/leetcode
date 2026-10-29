
import java.util.*;

class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;

        // Store: enqueue time, processing time, original index
        int[][] sortedtask = new int[n][3];

        for (int i = 0; i < n; i++) {
            sortedtask[i][0] = tasks[i][0];
            sortedtask[i][1] = tasks[i][1];
            sortedtask[i][2] = i;
        }

        // Sort by enqueue time
        Arrays.sort(sortedtask,
            (a, b) -> Integer.compare(a[0], b[0]));

        // Min-heap: processing time first, then original index
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[2], b[2]);
        });

        int[] result = new int[n];
        int idx = 0;
        int count = 0;
        long time = 0;

        while (count < n) {

            // If no task is available, jump to the next enqueue time
            if (pq.isEmpty() && idx < n && time < sortedtask[idx][0]) {
                time = sortedtask[idx][0];
            }

            // Add every task available at the current time
            while (idx < n && sortedtask[idx][0] <= time) {
                pq.offer(sortedtask[idx]);
                idx++;
            }

            // Execute the task with the shortest processing time
            int[] task = pq.poll();

            result[count] = task[2];
            time += task[1];
            count++;
        }

        return result;
    }
}
