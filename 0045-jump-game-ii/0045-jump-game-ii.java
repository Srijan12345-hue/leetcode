import java.util.*;

class Solution {

    int n;
    int[] dp;

    private int solve(int idx, int[] nums) {

        // Destination reached
        if (idx >= n - 1) {
            return 0;
        }

        // Previously calculated
        if (dp[idx] != -1) {
            return dp[idx];
        }

        int minJump = Integer.MAX_VALUE;

        // Try every possible jump
        for (int i = 1; i <= nums[idx]; i++) {

            int next = idx + i;

            if (next < n) {

                int jumps = solve(next, nums);

                if (jumps != Integer.MAX_VALUE) {
                    minJump = Math.min(minJump, jumps + 1);
                }
            }
        }

        return dp[idx] = minJump;
    }

    public int jump(int[] nums) {

        n = nums.length;

        dp = new int[n];
        Arrays.fill(dp, -1);

        return solve(0, nums);
    }
}