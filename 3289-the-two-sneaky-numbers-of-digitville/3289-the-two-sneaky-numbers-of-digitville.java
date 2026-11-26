class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        Set<Integer> st = new HashSet<>();
        int[] ans = new int[2];
        int idx = 0;

        for (int num : nums) {
            if (!st.add(num)) {
                ans[idx++] = num;
            }
        }

        return ans;
    }
}