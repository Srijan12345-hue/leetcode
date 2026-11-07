
import java.util.*;

class pair {
    int key;   // server weight
    int value; // server index

    pair(int ke, int val) {
        this.key = ke;
        this.value = val;
    }
}

class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {

        PriorityQueue<pair> pqfree = new PriorityQueue<>((a, b) -> {
            if (a.key != b.key) {
                return Integer.compare(a.key, b.key);
            }
            return Integer.compare(a.value, b.value);
        });

        // [availableTime, weight, index]
        PriorityQueue<long[]> pqnotfree = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Long.compare(a[0], b[0]);
            }
            if (a[1] != b[1]) {
                return Long.compare(a[1], b[1]);
            }
            return Long.compare(a[2], b[2]);
        });

        int n = servers.length;
        int m = tasks.length;

        int[] result = new int[m];

        // Initially, all servers are free.
        for (int i = 0; i < n; i++) {
            pqfree.offer(new pair(servers[i], i));
        }

        long time = 0;

        for (int i = 0; i < m; i++) {

            time = Math.max(time, i);

            // Release servers whose tasks are completed.
            while (!pqnotfree.isEmpty() &&
                   pqnotfree.peek()[0] <= time) {

                long[] server = pqnotfree.poll();

                pqfree.offer(new pair(
                    (int) server[1],
                    (int) server[2]
                ));
            }

            // If no server is free, advance time.
            if (pqfree.isEmpty()) {

                time = Math.max(time, pqnotfree.peek()[0]);

                while (!pqnotfree.isEmpty() &&
                       pqnotfree.peek()[0] <= time) {

                    long[] server = pqnotfree.poll();

                    pqfree.offer(new pair(
                        (int) server[1],
                        (int) server[2]
                    ));
                }
            }

            // Select the best available server.
            pair p = pqfree.poll();

            result[i] = p.value;

            // Assign the task.
            long availableTime = time + tasks[i];

            pqnotfree.offer(new long[]{
                availableTime,
                p.key,
                p.value
            });
        }

        return result;
    }
}
