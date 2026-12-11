class Solution {
    public int countKDifference(int[] nums, int k) {
        // this problem can be solved into threee appproach
        // approach 1-> t.c= O(n^2) and s.c= o(1)
        // approach 2 -> t.c= o(n) and s.c=o(n)
        //approach 3-> t.c= O(n) and s.c=O(1)
        // i write code in the approach 3    
        int res=0;
        int[] count=new int[101]; 

        for(int num : nums){
            count[num] ++;
        }

        for(int i=0; i< 101- k; i++){
            res += count[i]*count[i+k];
        } 
        return res;
    }
}