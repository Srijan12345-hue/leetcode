class Solution {
    public int minOperations(int[] nums, int k) {
        //in this problem we have to return min op to makexorequal to k
        int totalxor=0;

        for(int num : nums){
            totalxor ^= num;
        }

        int ans= totalxor ^ k;
        return Integer.bitCount(ans);
    }
}