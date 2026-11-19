class Solution {
    public int minimizeSum(int[] nums) {
        // in this problem there are three condition we have ton return minimum elemement of them
        // first we have to sort the nums
        int n= nums.length;
        Arrays.sort(nums);

        // first case :  change is done in two largest element nums[n-1] & nums[n-2]
        int ans= nums[n-3] - nums[0];
        // second case : change is done in one largest element and one smallest element nums[n-1] & nums[0]
        ans=Math.min(ans, nums[n-2]- nums[1]);
        // third case : change is done in two smallest number nums[0] & nums[1]
        ans= Math.min(ans, nums[n-1] - nums[2]);
        return ans;

    }
}