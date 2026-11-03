class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int count = 0;

        for (int i = 1; i < n; i++) {
            if (nums[i - 1] >= nums[i]) {
                int operations = nums[i - 1] - nums[i] + 1;

                count += operations;
                nums[i] += operations;
            }
        }

        return count;
    }
}