
import java.util.*;

class Solution {
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = wage.length;

        // Store {wage / quality ratio, quality}
        List<double[]> workerRatio = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            workerRatio.add(new double[]{
                (double) wage[i] / quality[i],
                quality[i]
            });
        }

        // Sort by ratio in ascending order
        workerRatio.sort((a, b) -> Double.compare(a[0], b[0]));

        // Max heap: largest quality comes out first
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        double sum = 0.0;
        double result = Double.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            double ratio = workerRatio.get(i)[0];
            int q = (int) workerRatio.get(i)[1];

            pq.offer(q);
            sum += q;

            // Keep only k workers with smallest qualities
            if (pq.size() > k) {
                sum -= pq.poll();
            }

            // Calculate cost when exactly k workers remain
            if (pq.size() == k) {
                result = Math.min(result, ratio * sum);
            }
        }

        return result;
    }
}
