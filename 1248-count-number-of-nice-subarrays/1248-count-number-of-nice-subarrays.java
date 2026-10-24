
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    public int atMost(int[] nums, int k) {
        int n = nums.length;
        int r = 0;
        int l = 0;
        int count = 0;
        int odd = 0;

        if (k < 0) return 0;

        while (r < n) {
            if (nums[r] % 2 != 0) {
                odd++;
            }

            while (odd > k) {
                if (nums[l] % 2 != 0) {
                    odd--;
                }
                l++;
            }

            count += r - l + 1;
            r++;
        }

        return count;
    }
}
