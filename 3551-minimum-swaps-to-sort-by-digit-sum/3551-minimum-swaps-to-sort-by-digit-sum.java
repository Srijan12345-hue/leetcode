
import java.util.*;

class Solution {
    int[] digitsum(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            int sum = 0;
            int num = nums[i];

            while (num > 0) {
                int dig = num % 10;
                sum += dig;
                num /= 10;
            }

            arr[i] = sum;
        }

        return arr;
    }

    public int minSwaps(int[] nums) {
        int n = nums.length;
        int[] ds = digitsum(nums);

        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = nums[i];
            arr[i][1] = ds[i];
        }

        Arrays.sort(arr, (a, b) -> {
            if (a[1] != b[1]) {
                return a[1] - b[1];
            }
            return a[0] - b[0];
        });

        Map<Integer, Integer> pos = new HashMap<>();

        for (int i = 0; i < n; i++) {
            pos.put(nums[i], i);
        }

        boolean[] visited = new boolean[n];
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (visited[i] || pos.get(arr[i][0]) == i) {
                continue;
            }

            int j = i;
            int cycle = 0;

            while (!visited[j]) {
                visited[j] = true;
                j = pos.get(arr[j][0]);
                cycle++;
            }

            ans += cycle - 1;
        }

        return ans;
    }
}
