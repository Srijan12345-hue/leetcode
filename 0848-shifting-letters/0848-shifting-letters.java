class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n=shifts.length;
        char [] c= s.toCharArray();
        int [] latesum= new int[n];
        latesum[n-1]=shifts[n-1] % 26;
        for(int i=n-2; i>=0; i--){
            latesum[i]=latesum[i+1 ]+shifts[i]  % 26;
        }
        // for(int l : latesum){
        // System.out.print(l+" ");
        // }
        StringBuilder ans= new StringBuilder();
        for(int i=0; i<n; i++){
            int code='a'+((c[i]- 'a')+ latesum[i]) % 26;
            char ch= (char) code;
            ans.append(ch);
        }


        return ans.toString();
        
    }
}