
class Solution {
    public int longestSubarray(int[] nums, int k) {

        int n = nums.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            int sum = 0;
            Set<Integer> st = new HashSet<>();

            for (int j = i; j < n; j++) {

                sum += nums[j];

                int rem = ((sum % k) + k) % k;

                // No negation required
                if (rem == 0) {
                    ans = Math.max(ans, j - i + 1);
                }

                // Include current element's negation possibility
                int value = ((2 * nums[j]) % k + k) % k;
                st.add(value);

                // Check whether any element can be negated
                if (st.contains(rem)) {
                    ans = Math.max(ans, j - i + 1);
                }
            }
        }

        return ans;
    }
}
