class Solution {
    public int minMoves(int[] nums) {
        int n= nums.length;
        int max=0;
        int ans=0;
        for(int i=0; i< n; i++){
            max = Math.max(max, nums[i]);
        }
         for(int num : nums){
           ans += max- num;
         }
         return ans;
    }
}