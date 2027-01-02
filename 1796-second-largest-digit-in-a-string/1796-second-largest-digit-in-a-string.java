class Solution {
    public int secondHighest(String s) {
        // we have to traverse the whole string and two integer variable called as first and seccond

        int n= s.length();
        int first=-1;
        int second=-1;
        char [] ch= s.toCharArray();
        for(int i=0; i < n; i++){
            char c= ch[i];
            if(Character.isDigit(c)){
                int co= c- '0';
                if( co > first){
                    second=first;
                    first= co;
                }
                else if(co < first && co > second){
                    second= co;
                }

            }
        }
        return second;
        
    }
}