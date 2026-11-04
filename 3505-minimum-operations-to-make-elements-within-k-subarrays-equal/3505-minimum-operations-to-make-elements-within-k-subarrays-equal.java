
import java.util.*;

class Solution {

    class Fenwick {
        int n;
        long[] bit;

        Fenwick(int n) {
            this.n = n;
            bit = new long[n + 1];
        }

        void update(int index, long value) {
            while (index <= n) {
                bit[index] += value;
                index += index & -index;
            }
        }

        long query(int index) {
            long sum = 0;

            while (index > 0) {
                sum += bit[index];
                index -= index & -index;
            }

            return sum;
        }

        // Find the index of the kth smallest element.
        int findKth(int k) {
            int index = 0;

            int step = Integer.highestOneBit(n);

            for (; step > 0; step >>= 1) {
                int next = index + step;

                if (next <= n && bit[next] < k) {
                    index = next;
                    k -= (int) bit[next];
                }
            }

            return index + 1;
        }
    }

    public long minOperations(int[] nums, int x, int k) {

        int n = nums.length;

        // Step 1: Coordinate compression.
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int m = 0;

        for (int val : sorted) {
            if (m == 0 || sorted[m - 1] != val) {
                sorted[m++] = val;
            }
        }

        int[] values = Arrays.copyOf(sorted, m);

        // Step 2: Two Fenwick trees.
        // One stores frequencies, the other stores sums.
        Fenwick countBIT = new Fenwick(m);
        Fenwick sumBIT = new Fenwick(m);

        // Step 3: Calculate the cost of every window.
        long[] cost = new long[n - x + 1];

        long windowSum = 0;

        for (int i = 0; i < n; i++) {

            int idx = Arrays.binarySearch(values, nums[i]) + 1;

            // Insert current element.
            countBIT.update(idx, 1);
            sumBIT.update(idx, nums[i]);
            windowSum += nums[i];

            // Remove element outside the window.
            if (i >= x) {
                int oldIdx =
                    Arrays.binarySearch(values, nums[i - x]) + 1;

                countBIT.update(oldIdx, -1);
                sumBIT.update(oldIdx, -nums[i - x]);

                windowSum -= nums[i - x];
            }

            // Calculate cost for a complete window.
            if (i >= x - 1) {

                int medianPosition = (x + 1) / 2;

                int medianIdx = countBIT.findKth(medianPosition);

                long median = values[medianIdx - 1];

                long leftCount = countBIT.query(medianIdx);
                long leftSum = sumBIT.query(medianIdx);

                long rightCount = x - leftCount;
                long rightSum = windowSum - leftSum;

                long leftCost =
                    median * leftCount - leftSum;

                long rightCost =
                    rightSum - median * rightCount;

                cost[i - x + 1] = leftCost + rightCost;
            }
        }

        // Step 4: Dynamic programming.
        long INF = Long.MAX_VALUE / 4;

        // prev[i] = minimum cost using t-1 windows
        // within the first i elements.
        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        // Zero windows cost zero for every prefix.
        Arrays.fill(prev, 0);

        for (int t = 1; t <= k; t++) {

            Arrays.fill(curr, INF);

            for (int i = 1; i <= n; i++) {

                // Option 1: Skip the current element.
                curr[i] = curr[i - 1];

                // Option 2: Select a window ending at i-1.
                if (i >= x && prev[i - x] != INF) {

                    long take =
                        prev[i - x] + cost[i - x];

                    curr[i] = Math.min(curr[i], take);
                }
            }

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return prev[n];
    }
}
