class Solution {
    boolean solve(int idx, Set<String> set,String s, int n,int [] dp){
        if(idx== n) return true;
        if(dp[idx] != -1) return dp[idx]==1;
        if(set.contains(s)) return true;
        for(int i=idx +1; i<= n;i++){
            String temp= s.substring(idx,i);
            if(set.contains(temp) && solve(i,set,s,n, dp)){
                dp[idx]=1;
             return true;
            }
        }
        dp[idx]=0;
        return false;

    }
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set= new HashSet<>(wordDict);
         int n=s.length();
         int [] dp= new int[n];
         Arrays.fill(dp,-1);
         return solve(0, set,s, n,dp);
        
    }
}