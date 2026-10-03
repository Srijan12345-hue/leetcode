class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans= new ArrayList<>();
        List<String> curr= new ArrayList<>();
        solve( s,0,curr,ans);
        return ans;
    }
    public void solve(String s, int ind, List<String> curr, List<List<String>> ans){
        if(ind == s.length()){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i=ind; i<s.length(); i++){
            if(ispallindrome(s, ind, i)){
                curr.add(s.substring(ind, i+1));
                solve(s, i+1, curr, ans);
                curr.remove(curr.size()-1);
            }
        }
        
        
    }
    public boolean ispallindrome(String s, int start, int end){
        while(start <= end){
            if(s.charAt(start++) != s.charAt(end--)){
                return false;
            }
        }
        return true;
    }
}