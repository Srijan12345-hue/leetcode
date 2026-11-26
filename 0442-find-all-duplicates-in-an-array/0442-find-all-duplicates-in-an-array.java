class Solution {
    public List<Integer> findDuplicates(int[] nums) {
         Set<Integer> st = new HashSet<>();
        List<Integer> ans = new ArrayList<>();

        for (int num : nums) {
            if (st.contains(num)) {
                ans.add(num);
            } else {
                st.add(num);
            }
        }
        return ans;
    }
}