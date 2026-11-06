
import java.util.*;

class Solution {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {

        // Sort logs by timestamp.
        Arrays.sort(logs, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        // Store query time and original index.
        int[][] query = new int[queries.length][2];

        for (int i = 0; i < queries.length; i++) {
            query[i][0] = queries[i];
            query[i][1] = i;
        }

        // Sort queries by time.
        Arrays.sort(query, (a, b) ->
            Integer.compare(a[0], b[0])
        );

        int[] result = new int[queries.length];

        Map<Integer, Integer> mp = new HashMap<>();

        int left = 0;
        int right = 0;

        for (int j = 0; j < query.length; j++) {

            int time = query[j][0];
            int start = time - x;

            // Add logs with timestamp <= query time.
            while (right < logs.length &&
                   logs[right][1] <= time) {

                int server = logs[right][0];

                mp.put(server, mp.getOrDefault(server, 0) + 1);

                right++;
            }

            // Remove logs with timestamp < start.
            while (left < right &&
                   logs[left][1] < start) {

                int server = logs[left][0];

                int count = mp.get(server);

                if (count == 1) {
                    mp.remove(server);
                } else {
                    mp.put(server, count - 1);
                }

                left++;
            }

            // Servers without requests in the interval.
            result[query[j][1]] = n - mp.size();
        }

        return result;
    }
}
