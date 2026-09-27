class Solution {
    public String reverseParentheses(String s) {
        StringBuilder ans= new StringBuilder(s);

        while(true){
            int right=-1;
            for(int i=0;i< ans.length();i++){
                if(ans.charAt(i)==')'){
                    right=i;
                    break;
                }
                    
            }

            if(right==-1) break;
            int left=right-1;
            while(ans.charAt(left) != '('){
                left--;
            }

            int i= left +1;
            int j=right -1;
             while(i < j){
                char temp=ans.charAt(i);
                ans.setCharAt(i, ans.charAt(j));
                ans.setCharAt(j, temp);

                i++;
                j--;
             }

             ans.deleteCharAt(right);
             ans.deleteCharAt(left);
        }
     
        return ans.toString();
    }
}