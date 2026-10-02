class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> curr= new ArrayList<>();
        solve(candidates,0,curr,0,target,ans);
        return ans;
    }
    public void solve(int [] arr, int ind, List<Integer> curr, int sum,int s, List<List<Integer>> ans){
        if(sum == s){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(sum > s|| ind == arr.length) return;
        //take
        if(arr[ind] <= s){
            curr.add(arr[ind]);
            //sum += arr[ind];
            solve(arr, ind, curr,sum + arr[ind],s,ans );
            //sum-= arr[ind];
            curr.remove(curr.size()-1);
        }
         solve (arr,ind+1, curr, sum, s,ans);
    }
}
