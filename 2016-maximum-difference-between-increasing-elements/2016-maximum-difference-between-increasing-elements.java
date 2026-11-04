class Solution {
    public int maximumDifference(int[] nums) {
        int n = nums.length;

        int minel = nums[0];
        int maxdiff = -1;

        for (int j = 1; j < n; j++) {
            if (nums[j] > minel) {
                maxdiff = Math.max(maxdiff, nums[j] - minel);
            } else {
                minel = nums[j];
            }
        }

        return maxdiff;
    }
}