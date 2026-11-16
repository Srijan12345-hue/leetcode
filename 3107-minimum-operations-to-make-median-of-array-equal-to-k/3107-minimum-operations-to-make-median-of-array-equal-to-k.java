
import java.util.*;

class Solution {
    public long minOperationsToMakeMedianK(int[] nums, int k) {

        int n = nums.length;
        int mid = n / 2;

        Arrays.sort(nums);

        long op = Math.abs((long) nums[mid] - k);

        // Process left side
        for (int i = mid - 1; i >= 0; i--) {

            if (nums[i] > k) {
                op += nums[i] - k;
            } else {
                break;
            }
        }

        // Process right side
        for (int i = mid + 1; i < n; i++) {

            if (nums[i] < k) {
                op += k - nums[i];
            } else {
                break;
            }
        }

        return op;
    }
}
