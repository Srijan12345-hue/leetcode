class Solution {
    public int minimumChairs(String s) {
        int curr=0;
        int max=Integer.MIN_VALUE;
        int n= s.length();
        char[] ch= s.toCharArray();
        for(int i=0; i< n; i++){
            if(ch[i]=='E'){
                curr++;
                max= Math.max(max, curr);
            }else{
                curr--;
            }
        }
        return max;
    }
}