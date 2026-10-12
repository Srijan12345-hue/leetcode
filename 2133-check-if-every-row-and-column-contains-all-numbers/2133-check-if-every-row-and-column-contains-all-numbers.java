class Solution {
    public boolean checkValid(int[][] matrix) {
        int n=matrix.length;
        for(int i=0; i< n; i++){ 
              boolean[] row = new boolean[n + 1];
            boolean[] col = new boolean[n + 1];

            for(int j=0;j< n; j++){
              int r= matrix[i][j];
              int c= matrix[j][i];
                if(r < 0 || r> n || row[r]) return false;
                if( c<0 || c> n || col[c]) return false;
                 row[r]= true;
                 col[c]= true;
            }
        }
        return true;
    }
}