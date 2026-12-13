class Solution {
    public String replaceDigits(String s) {
        int n= s.length();
        char[] ch= s.toCharArray();
        StringBuilder ans= new StringBuilder();
        ans.append(ch[0]);
        for(int i=1; i< n; i++){
            if(!Character.isDigit(ch[i])){
                ans.append(ch[i]);
            }
            else{
                int code= ch[i]+ (ch[i-1]-'0') ;
                char chl= (char) code;
                ans.append(chl);
            }
        }
        return ans.toString();
    }
}