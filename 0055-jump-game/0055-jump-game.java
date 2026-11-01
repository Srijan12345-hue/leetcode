class Solution {
    public boolean canJump(int[] nums) {
        int n= nums.length;

        int maxreacheable=0;

        for(int i=0; i< n; i++){
            if(i > maxreacheable){
                return false;
            }

            maxreacheable= Math.max(maxreacheable, i + nums[i]);
        }
        return true;
    }
}