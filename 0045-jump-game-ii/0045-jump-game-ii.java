import java.util.*;

class Solution {

  

    // private int solve(int idx, int[] nums) {

    //     // Destination reached
    //     if (idx >= n - 1) {
    //         return 0;
    //     }

    //     // Previously calculated
    //     if (dp[idx] != -1) {
    //         return dp[idx];
    //     }

    //     int minJump = Integer.MAX_VALUE;

    //     // Try every possible jump
    //     for (int i = 1; i <= nums[idx]; i++) {

    //         int next = idx + i;

    //         if (next < n) {

    //             int jumps = solve(next, nums);

    //             if (jumps != Integer.MAX_VALUE) {
    //                 minJump = Math.min(minJump, jumps + 1);
    //             }
    //         }
    //     }

    //     return dp[idx] = minJump;
    // }

    public int jump(int[] nums) {

    //   int  n = nums.length;

    //   int[]  dp = new int[n];
    //     Arrays.fill(dp, Integer.MAX_VALUE);

    //     dp[n -1]=0;

    //     for(int i=n-2; i>=0 ; i--){
    //         for(int j=1; j< nums[i] && i+j < n; i++){
    //             if(dp[i + j] != Integer.MAX_VALUE){
    //                 dp[i]= Math.min(dp[i],1 + dp[i + j]);
    //             }
    //         }


    //     }
    //     return dp[0];
     int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {

            farthest = Math.max(farthest, i + nums[i]);

            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }

        return jumps;
    }
}