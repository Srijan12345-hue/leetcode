class Solution {
    public int findCenter(int[][] edges) {
        //here we have to find the center of the star graph we have to see two edges if same point came twice then that is the center return it
        int[] first= edges[0];
        int [] second= edges[1];
         return(first[0]== second[0]|| first[0]== second[1])
            ? first[0] : first[1];
         
        
    }
}