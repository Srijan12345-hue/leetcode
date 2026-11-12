
class Solution {
    public void nextPermutation(int[] nums) {

        int n = nums.length;

        // Step 1: Find the pivot
        int gind = -1;

        for (int i = n - 1; i > 0; i--) {
            if (nums[i] > nums[i - 1]) {
                gind = i - 1;
                break;
            }
        }

        // Step 2: If no pivot exists, reverse entire array
        if (gind == -1) {
            reverse(nums, 0, n - 1);
            return;
        }

        // Step 3: Find the smallest greater element from right
        int sind = -1;

        for (int i = n - 1; i > gind; i--) {
            if (nums[i] > nums[gind]) {
                sind = i;
                break;
            }
        }

        // Step 4: Swap
        int temp = nums[gind];
        nums[gind] = nums[sind];
        nums[sind] = temp;

        // Step 5: Reverse the suffix
        reverse(nums, gind + 1, n - 1);
    }

    void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}