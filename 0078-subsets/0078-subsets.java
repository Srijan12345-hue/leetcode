class Solution {

    public void solve(int[] arr, int ind,
                      List<Integer> curr,
                      List<List<Integer>> ans) {

        // Base case
        if (ind == arr.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        // Don't take the current element
        solve(arr, ind + 1, curr, ans);

        // Take the current element
        curr.add(arr[ind]);

        solve(arr, ind + 1, curr, ans);

        // Backtrack
        curr.remove(curr.size() - 1);
    }

    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        solve(nums, 0, curr, ans);

        return ans;
    }
}