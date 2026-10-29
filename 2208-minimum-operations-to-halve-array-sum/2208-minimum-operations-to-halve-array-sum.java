
import java.util.*;

class Solution {
    public int halveArray(int[] nums) {
        PriorityQueue<Double> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        double sum = 0;

        for (int num : nums) {
            sum += num;
            pq.offer((double) num);
        }

        double target = sum / 2.0;
        double reduced = 0;
        int count = 0;

        while (reduced < target) {
            double max = pq.poll();

            double half = max / 2.0;

            reduced += half;
            pq.offer(half);

            count++;
        }

        return count;
    }
}
