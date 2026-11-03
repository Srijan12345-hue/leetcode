
class Solution {
    public List<Integer> minSubsequence(int[] nums) {

        Arrays.sort(nums);

        int sum = 0;
        int actualsum = 0;

        List<Integer> ans = new ArrayList<>();

        // Calculate total sum
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        // Traverse from largest to smallest
        for (int i = nums.length - 1; i >= 0; i--) {

            ans.add(nums[i]);

            actualsum += nums[i];

            sum -= nums[i];

            if (actualsum > sum) {
                return ans;
            }
        }

        return ans;
    }
}
