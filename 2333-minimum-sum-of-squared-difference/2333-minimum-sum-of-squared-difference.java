
class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int m = nums1.length;
        long sum = 0;
        long td = 0;
        int[] diff = new int[m];
        int max = 0;

        long k = (long) k1 + k2;

        for (int i = 0; i < m; i++) {
            diff[i] = Math.abs(nums1[i] - nums2[i]);
            td += diff[i];
            max = Math.max(max, diff[i]);
        }

        if (td <= k) return 0;

        // Removed your while(k > 0) loop

        int left = 0;
        int right = max;

        while (left < right) {
            int mid = left + (right - left) / 2;
            long needed = 0;

            for (int d : diff) {
                if (d > mid) {
                    needed += d - mid;
                }
            }

            if (needed <= k) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        // Reduce differences to left
        long used = 0;

        for (int i = 0; i < m; i++) {
            used += Math.max(0, diff[i] - left);
            diff[i] = Math.min(diff[i], left);
        }

        // Use remaining operations
        long remaining = k - used;

        for (int i = 0; i < m && remaining > 0; i++) {
            if (diff[i] == left && diff[i] > 0) {
                diff[i]--;
                remaining--;
            }
        }

        // Calculate final sum
        for (int d : diff) {
            sum += (long) d * d;
        }

        return sum;
    }
}
