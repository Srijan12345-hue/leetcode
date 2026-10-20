class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;

        int[] prefMax = new int[n + 1];
        int[] suffMin = new int[n + 1];
        int[] drops = new int[n + 1];

        prefMax[0] = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            prefMax[i + 1] = Math.max(prefMax[i], nums[i]);
        }

        suffMin[n] = Integer.MAX_VALUE;

        for (int i = n - 1; i >= 0; i--) {
            suffMin[i] = Math.min(suffMin[i + 1], nums[i]);
        }

        for (int i = 1; i < n; i++) {
            drops[i + 1] = drops[i];

            if (nums[i - 1] > nums[i]) {
                drops[i + 1]++;
            }
        }

        int answer = 0;

        for (int k = 1; k <= n; k++) {
            if (n % k != 0) continue;

            boolean valid = true;

            for (int start = 0; start < n; start += k) {
                int end = start + k - 1;
                int circularDrops = drops[end + 1] - drops[start + 1];

                if (nums[end] > nums[start]) {
                    circularDrops++;
                }

                if (circularDrops > 1 ||
                    (start > 0 && prefMax[start] > suffMin[start])) {
                    valid = false;
                    break;
                }
            }

            if (valid) answer += k;
        }

        return answer;
    }
}