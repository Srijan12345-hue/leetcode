class Solution {
    public int minAddToMakeValid(String s) {
        int count=0;
        int cnt=0;
        int n= s.length();
        for(int i=0; i<n;i++){
            if(s.charAt(i)=='('){
                count ++;
            }
          
            else{
                if(count > 0){
                    count--;
                }
                else{
                    cnt++;
                }
            }
        }
        return count+cnt;
    }
}