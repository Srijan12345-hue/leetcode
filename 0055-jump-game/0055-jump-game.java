import java.util.*;

class Solution {

    int[] dp;
    int n;

    private boolean solve(int idx, int[] nums) {

        if (idx >= n - 1) {
            return true;
        }

        if (dp[idx] != -1) {
            return dp[idx] == 1;
        }

        for (int i = 1; i <= nums[idx]; i++) {

            if (idx + i < n && solve(idx + i, nums)) {
                dp[idx] = 1;
                return true;
            }
        }

        dp[idx] = 0;
        return false;
    }

    public boolean canJump(int[] nums) {

        n = nums.length;

        dp = new int[n];

        Arrays.fill(dp, -1);

        return solve(0, nums);
    }
}