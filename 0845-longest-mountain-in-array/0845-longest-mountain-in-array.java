
class Solution {
    public int longestMountain(int[] arr) {
        int n = arr.length;
        int longest = 0;
        int i = 1;

        while (i < n - 1) {

            // Find the peak
            if (arr[i] > arr[i - 1] &&
                arr[i] > arr[i + 1]) {

                int left = i;
                int right = i;

                // Find the start of the mountain
                while (left > 0 &&
                       arr[left] > arr[left - 1]) {
                    left--;
                }

                // Find the end of the mountain
                while (right < n - 1 &&
                       arr[right] > arr[right + 1]) {
                    right++;
                }

                // Calculate mountain length
                longest = Math.max(
                    longest, right - left + 1
                );

                // Continue searching after this mountain
                i = right;
            } else {
                i++;
            }
        }

        return longest;
    }
}
