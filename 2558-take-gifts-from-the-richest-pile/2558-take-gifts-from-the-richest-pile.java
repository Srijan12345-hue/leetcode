
import java.util.*;

class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Long> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        long sum = 0;

        for (int gift : gifts) {
            pq.offer((long) gift);
            sum += gift;
        }

        while (!pq.isEmpty() && k > 0) {
            long top = pq.poll();

            long remaining = (long) Math.sqrt(top);

            sum -= top - remaining;

            pq.offer(remaining);
            k--;
        }

        return sum;
    }
}
