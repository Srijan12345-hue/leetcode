import java.util.*;

class Solution {
    long[][] pt;
    long mod = 1000000007L;

    long solve(int[] nums) {
        int n = nums.length;

        if (n < 3) {
            return 1;
        }

        int root = nums[0];

        List<Integer> leftList = new ArrayList<>();
        List<Integer> rightList = new ArrayList<>();

        for (int i = 1; i < n; i++) {
            if (nums[i] < root) {
                leftList.add(nums[i]);
            } else {
                rightList.add(nums[i]);
            }
        }

        int[] left = leftList.stream()
                .mapToInt(Integer::intValue)
                .toArray();

        int[] right = rightList.stream()
                .mapToInt(Integer::intValue)
                .toArray();

        long x = solve(left);
        long y = solve(right);

        long z = pt[n - 1][left.length];

        return (((x * y) % mod) * z) % mod;
    }

    public int numOfWays(int[] nums) {
        int n = nums.length;

        pt = new long[n + 1][n + 1];

        // Build Pascal's Triangle
        for (int i = 0; i <= n; i++) {
            pt[i][0] = 1;
            pt[i][i] = 1;

            for (int j = 1; j < i; j++) {
                pt[i][j] =
                    (pt[i - 1][j - 1] + pt[i - 1][j]) % mod;
            }
        }

        return (int) ((solve(nums) - 1 + mod) % mod);
    }
}