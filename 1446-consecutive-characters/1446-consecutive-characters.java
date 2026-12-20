class Solution {
    public int maxPower(String s) {
        int n=s.length();
        int ans=Integer.MIN_VALUE;
        int count=0;
        char[] ch=s.toCharArray();
        for(int i=0; i< n; i++){
            if(i >0 && ch[i]==ch[i-1]){
                count ++;
            }
            else{
                ans=Math.max(ans, count);
                count =1;
            }
            ans= Math.max(ans, count);
        }
        return ans;
    }
}