
import java.util.*;

class Solution {
    public String longestDiverseString(int a, int b, int c) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (x, y) -> y[0] - x[0]
        );

        if (a > 0) pq.offer(new int[]{a, 'a'});
        if (b > 0) pq.offer(new int[]{b, 'b'});
        if (c > 0) pq.offer(new int[]{c, 'c'});

        StringBuilder result = new StringBuilder();

        while (!pq.isEmpty()) {
            int[] first = pq.poll();
            int count = first[0];
            char currChar = (char) first[1];

            int n = result.length();

            // If using the most frequent character creates
            // three consecutive identical characters
            if (n >= 2 &&
                result.charAt(n - 1) == currChar &&
                result.charAt(n - 2) == currChar) {

                if (pq.isEmpty()) {
                    break;
                }

                // Use the second most frequent character
                int[] second = pq.poll();
                result.append((char) second[1]);

                second[0]--;

                if (second[0] > 0) {
                    pq.offer(second);
                }

                // Put the first character back unchanged
                pq.offer(first);

            } else {
                result.append(currChar);
                count--;

                if (count > 0) {
                    pq.offer(new int[]{count, currChar});
                }
            }
        }

        return result.toString();
    }
}
