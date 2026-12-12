class Solution {
    public long maxProduct(int[] nums) {
        int max=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(int num : nums){
            if(Math.abs(num) > max){
                max2=max;
                max=Math.abs(num);
            }
            else if(Math.abs(num) > max2){
                max2=Math.abs(num);
            }

        }
        return 1L * max * max2 * 100000;
    }
}