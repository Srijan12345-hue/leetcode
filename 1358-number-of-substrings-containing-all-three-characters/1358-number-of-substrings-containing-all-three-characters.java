class Solution {
    public int numberOfSubstrings(String s) {
        char [] ch= s.toCharArray();
        int r=0;
        int cnt=0;
        int [] charfreq= new int[3];
        Arrays.fill(charfreq, -1);
        while(r < ch.length){
            charfreq[ch[r] -'a']= r;
            if(charfreq[0] != -1 || charfreq[1] != -1 || charfreq[2]  != -1){
                cnt += (1+ Math.min(charfreq[0], Math.min(charfreq[1],charfreq[2])));
            }
            r++;
        }
        return cnt;
    }
}