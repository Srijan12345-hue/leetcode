import java.util.*;

class Solution {

    private int findtarget(int[] nums, int target) {
        int l = 0;
        int r = nums.length;

        while (l < r) {
            int mid = l + (r - l) / 2;

            if (nums[mid] < target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        return l;
    }

    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {

        Arrays.sort(arr2);

        int count = 0;

        for (int i = 0; i < arr1.length; i++) {

            int index = findtarget(arr2, arr1[i] - d);

            if (index == arr2.length ||
                arr2[index] > arr1[i] + d) {

                count++;
            }
        }

        return count;
    }
}