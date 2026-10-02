class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        solve(nums, 0, curr, ans);

        return ans;
    }

    public void solve(int[] arr, int ind,
                      List<Integer> curr,
                      List<List<Integer>> ans) {

        // Add current subset
        ans.add(new ArrayList<>(curr));

        for (int i = ind; i < arr.length; i++) {

            // Skip duplicate values at the same level
            if (i > ind && arr[i] == arr[i - 1]) {
                continue;
            }

            // Take
            curr.add(arr[i]);

            solve(arr, i + 1, curr, ans);

            // Backtrack
            curr.remove(curr.size() - 1);
        }
    }
}