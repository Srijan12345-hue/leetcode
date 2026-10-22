
class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;

        int inc = 0;
        int dec = 0;

        for (int i = 1; i < n; i++) {
            if (nums[i] == (nums[i - 1] + 1) % n) {
                inc++;
            }

            if (nums[i - 1] == (nums[i] + 1) % n) {
                dec++;
            }
        }

        if (inc == n - 1) {
            if (nums[0] == 0) {
                return 0;
            }

            int left = n - nums[0];
            int right = nums[0] + 2;

            return Math.min(left, right);
        }

        else if (dec == n - 1) {
            int left = nums[0] + 2;
            int right = n - nums[0];

            return Math.min(left, right);
        }

        return -1;
    }
}
