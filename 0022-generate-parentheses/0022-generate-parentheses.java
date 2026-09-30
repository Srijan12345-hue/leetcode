class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans= new ArrayList<>();
        solve(n,"",0,0,ans);
        return ans;
    }
    public  void solve(int n, String curr,int o,int c, List<String> ans){
        if(curr.length()==2*n){
            ans.add(curr);
            return;
        }
         if(o< n) {

         solve(n, curr+"(",o+1,c, ans);

         }
         if(c<o){

        solve(n, curr+")",o,c+1, ans);
         }
    } 
}