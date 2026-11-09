
import java.util.*;

class Solution {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < heights.length - 1; i++) {

            int diff = heights[i + 1] - heights[i];

            // No resources needed
            if (diff <= 0) {
                continue;
            }

            // Initially use a ladder
            pq.offer(diff);

            // If we used more ladders than available,
            // use bricks for the smallest jump
            if (pq.size() > ladders) {
                bricks -= pq.poll();
            }

            // If bricks are insufficient, we cannot proceed
            if (bricks < 0) {
                return i;
            }
        }

        return heights.length - 1;
    }
}
