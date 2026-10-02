class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);   // IMPORTANT

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        solve(candidates, 0, curr, 0, target, ans);

        return ans;
    }

    public void solve(int[] arr, int ind, List<Integer> curr,
                      int sum, int s, List<List<Integer>> ans) {

        // Target reached
        if (sum == s) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        // Invalid
        if (sum > s || ind == arr.length) {
            return;
        }

        // TAKE
        if (sum + arr[ind] <= s) {

            curr.add(arr[ind]);

            // Move to next index because each element
            // can be used only once
            solve(arr, ind + 1, curr,
                  sum + arr[ind], s, ans);

            // Backtrack
            curr.remove(curr.size() - 1);
        }

        // DON'T TAKE
        int next = ind + 1;

        // Skip all duplicate values
        while (next < arr.length && arr[next] == arr[ind]) {
            next++;
        }

        solve(arr, next, curr, sum, s, ans);
    }
}