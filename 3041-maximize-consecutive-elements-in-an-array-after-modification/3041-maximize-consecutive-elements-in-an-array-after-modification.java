
class Solution {
    int n;
    int[][] dp;

    // Find the first occurrence of k from index i
    int findindex(int[] arr, int i, int k) {
        int left = i;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < k) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return (left < n && arr[left] == k) ? left : -1;
    }

    int solve(int i, int inc, int[] arr) {

        if (dp[i][inc] != -1) {
            return dp[i][inc];
        }

        int currval = arr[i] + inc;
        int len = 1;

        // Option 1: Select currval + 1 without incrementing
        int j = findindex(arr, i + 1, currval + 1);

        if (j != -1) {
            len = Math.max(len, 1 + solve(j, 0, arr));
        }

        // Option 2: Select currval and increment it by 1
        j = findindex(arr, i + 1, currval);

        if (j != -1) {
            len = Math.max(len, 1 + solve(j, 1, arr));
        }

        return dp[i][inc] = len;
    }

    public int maxSelectedElements(int[] nums) {
        n = nums.length;

        Arrays.sort(nums);

        dp = new int[n][2];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        int result = 0;

        for (int i = 0; i < n; i++) {
            result = Math.max(result, solve(i, 0, nums));
            result = Math.max(result, solve(i, 1, nums));
        }

        return result;
    }
}