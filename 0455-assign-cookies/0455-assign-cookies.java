class Solution {
    public int findContentChildren(int[] g, int[] s) {
        //first we have to sort two array
        Arrays.sort(g);
         Arrays.sort(s);
        // then we have to  store the length of the two array
        int m= g.length;
        int n= s.length;

        int i=0;
        int j=0;

        while(i < m && j< n)
        {
            if(g[i] <= s[j]){
                i++;
            }
            j++;
        }
        return i;
    }
}