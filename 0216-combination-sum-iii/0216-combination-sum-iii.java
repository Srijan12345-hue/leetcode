class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans= new ArrayList<>();
        List< Integer> curr= new ArrayList<>();
        int[] arr= new int[9];
        //int count=1;
        for(int i=0;i< 9; i++){
            arr[i]= i+1;

        }
        solve(arr,0,curr, 0, n,k,ans);
        return ans;
        
    }
    public void solve(int[] arr, int ind, List<Integer> curr, int  sum, int s, int k,List<List<Integer>> ans){
        if(curr.size()==k){
        if(sum==s){
            ans.add(new ArrayList<>(curr));
            return;

        }
        }
        if(sum > s || ind == arr.length) return;
        if( sum +arr[ind] <= s){
        curr.add(arr[ind]);
        solve(arr, ind+1,curr,sum+arr[ind],s,k, ans);
        curr.remove(curr.size()-1);
        }
        solve (arr, ind +1, curr, sum, s,k, ans);

    }
}