class Solution {
    public int minMoves(int[] nums) {
        // first find the minimum element and intialize with int min value
        // then count of nums[i] - min and return count as ans

        int n= nums.length;
        int min=Integer.MAX_VALUE;
        for(int num : nums){
            min= Math.min(min, num);
        }

        int count=0;
        for(int num : nums){
            count += num- min;
        }
        return count;
    }
}