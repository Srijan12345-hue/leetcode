
import java.util.*;

class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {

        List<Integer> ans = new ArrayList<>();

        int[] freq = new int[k];

        // Available servers
        TreeSet<Integer> st = new TreeSet<>();

        for (int i = 0; i < k; i++) {
            st.add(i);
        }

        // Min Heap: {finishTime, serverIndex}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        for (int j = 0; j < arrival.length; j++) {

            int time = arrival[j];

            // Step 1: Release servers that have finished
            while (!pq.isEmpty() && pq.peek()[0] <= time) {

                int[] arr = pq.poll();

                st.add(arr[1]);
            }

            // Step 2: If no server is available, skip request
            if (st.isEmpty()) {
                continue;
            }

            // Step 3: Find preferred server
            int preferred = j % k;

            Integer server = st.ceiling(preferred);

            // Step 4: Circular order
            if (server == null) {
                server = st.first();
            }

            // Step 5: Assign request
            st.remove(server);

            pq.offer(new int[]{
                time + load[j], server
            });

            // Step 6: Update frequency
            freq[server]++;
        }

        // Step 7: Find maximum frequency
        int max = 0;

        for (int f : freq) {
            max = Math.max(max, f);
        }

        // Step 8: Find busiest servers
        for (int i = 0; i < k; i++) {
            if (freq[i] == max) {
                ans.add(i);
            }
        }

        return ans;
    }
}
