class Solution {
    public boolean checkString(String s) {
        int a=-1;
        int b=-1;
        int n= s.length();
        for(int i=0; i< n; i++){
           if(s.charAt(i)=='a'){
            a= i;
           }
           else{
            b= i;
           }
    if (a != -1 && b != -1 && a > b) {
                return false;
            }
        }
        return true;
    }
}