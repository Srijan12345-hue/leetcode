import java.util.*;

class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {

        int k = nums.size();

        // {value, listIndex, elementIndex}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int max = Integer.MIN_VALUE;

        // Insert the first element of every list
        for (int i = 0; i < k; i++) {
            int value = nums.get(i).get(0);

            pq.offer(new int[]{value, i, 0});

            max = Math.max(max, value);
        }

        int start = 0;
        int end = 0;
        long bestRange = Long.MAX_VALUE;

        while (true) {

            int[] curr = pq.poll();

            int min = curr[0];
            int listIndex = curr[1];
            int elementIndex = curr[2];

            long currentRange = (long) max - min;

            // Update the smallest range
            if (currentRange < bestRange ||
                (currentRange == bestRange && min < start)) {

                bestRange = currentRange;
                start = min;
                end = max;
            }

            // If this list has no more elements, stop
            if (elementIndex + 1 >= nums.get(listIndex).size()) {
                break;
            }

            // Get next element from the same list
            int nextValue = nums.get(listIndex).get(elementIndex + 1);

            pq.offer(new int[]{
                nextValue,
                listIndex,
                elementIndex + 1
            });

            max = Math.max(max, nextValue);
        }

        return new int[]{start, end};
    }
}