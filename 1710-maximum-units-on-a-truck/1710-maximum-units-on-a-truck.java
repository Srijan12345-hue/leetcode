
import java.util.*;

class pair {
    int boxes;
    int element;

    pair(int box, int ele) {
        this.boxes = box;
        this.element = ele;
    }
}

class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {

        PriorityQueue<pair> pq =
            new PriorityQueue<>((a, b) ->
                Integer.compare(b.element, a.element));

        int count = 0;
        int ans = 0;

        // Insert all box types
        for (int i = 0; i < boxTypes.length; i++) {
            pq.offer(new pair(boxTypes[i][0], boxTypes[i][1]));
        }

        while (!pq.isEmpty() && count < truckSize) {

            pair p = pq.poll();

            int take = Math.min(p.boxes, truckSize - count);

            count += take;
            ans += take * p.element;
        }

        return ans;
    }
}
