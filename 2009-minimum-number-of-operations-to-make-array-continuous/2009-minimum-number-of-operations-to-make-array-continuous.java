
class Solution {
    public int minOperations(int[] nums) {

        int ans = Integer.MAX_VALUE;

        Set<Integer> st = new HashSet<>();
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            st.add(nums[i]);
        }

        int[] arr = new int[st.size()];
        int ind = 0;

        for (int num : st) {
            arr[ind++] = num;
        }

        Arrays.sort(arr);

        int j = 0;

        for (int i = 0; i < arr.length; i++) {

            while (j < arr.length && arr[j] < arr[i] + n) {
                j++;
            }

            int count = j - i;

            ans = Math.min(ans, n - count);
        }

        return ans;
    }
}
