class Solution {
    public String[] createGrid(int m, int n) {
        String[] grid= new String[m];

        for(int i=0 ; i<m; i++){
            char[] ch= new char[n];
            for(int j=0; j<n; j++){
                if(i==0 || j==n-1){
                    ch[j]='.';

                }
                else{
                    ch[j]='#';
                }
            }
            grid[i]= new String(ch);
        }
        return grid;
    }
}