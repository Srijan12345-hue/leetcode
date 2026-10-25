
import java.util.*;

class Solution {
    public int[] arrayRankTransform(int[] arr) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Add all elements to the min heap
        for (int n : arr) {
            pq.offer(n);
        }

        Map<Integer, Integer> mp = new HashMap<>();
        int rank = 1;

        // Assign ranks in ascending order
        while (!pq.isEmpty()) {
            int num = pq.poll();

            // Assign rank only if the number is not already mapped
            if (!mp.containsKey(num)) {
                mp.put(num, rank);
                rank++;
            }
        }

        // Replace elements with their ranks
        int[] ans = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            ans[i] = mp.get(arr[i]);
        }

        return ans;
    }
}
