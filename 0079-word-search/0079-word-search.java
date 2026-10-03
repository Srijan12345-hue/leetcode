class Solution {
    public boolean exist(char[][] board, String word) {
        boolean ans=false;
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i< m;i++){
            for(int j=0;j< n;j++){
                if(board[i][j]== word.charAt(0) && find(i,j,board,0, word, m,n)){
                    ans= true;
                }
            }
        }
        return ans;

    }
    boolean find( int i, int j, char[][] board, int ind,String word,int m,int n){
        if(ind== word.length()) return true;
        if(i < 0|| j < 0|| i >= m|| j >= n||board[i][j]== '$'|| board[i][j] != word.charAt(ind)) return false;
        char temp= board[i][j];
        board[i][j]= '$';
        //left
       boolean left= find(i, j-1, board, ind+1 , word, m,n);
        //right
         boolean right= find(i, j+1, board, ind+1 , word, m,n);

        // up
        boolean up= find(i-1, j, board, ind+1 , word, m,n);
        //down
        boolean down= find(i+1, j, board, ind+1, word, m,n);
         board[i][j]=temp;
        return left|| right|| up||down;
    }
}