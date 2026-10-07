class Solution {
    void solve(String s,int idx, String curr,int o, int c, int b,Set<String> ans ){
        if(idx== s.length()){
            if(o==0 && c==0 && b== 0){

            ans.add(curr);
            }
            return;
        }
        char temp= s.charAt(idx);
        if(temp=='('){
            
        solve ( s, idx+1, curr+ temp,o,c,b+1,ans);
        if(o >0){

        solve(s,idx+1,curr,o-1, c,b, ans);
        }

        }
        else if(temp==')'){
            if(b>0){

             solve ( s, idx+1, curr+ temp,o,c,b-1,ans);
            }

             if(c >0){
                 solve(s,idx+1,curr,o, c-1,b, ans);


             }

        }
        else{
            solve ( s, idx+1, curr+ temp,o,c,b,ans);

        }
    }
    public List<String> removeInvalidParentheses(String s) {
        
        int open=0;
        int close=0;
        for(char ch : s.toCharArray()){
            if(ch=='('){
                open++;
            }
            else if(ch==')'){
                if(open > 0){
                    open --;
                }
                else{
                    close ++;
                }
            }
        }
        Set<String> ans = new HashSet<>();

        solve(s, 0, "",
              open, close, 0,
              ans);

        return new ArrayList<>(ans);
    }
}