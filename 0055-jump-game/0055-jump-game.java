class Solution {
    public boolean canJump(int[] nums) {
        int n= nums.length;

        boolean [] t= new boolean[n+1];

        Arrays.fill( t, false);

        t[0]= true;
        

        for(int i=1; i< n+1; i++){

            for(int j= i-1; j>= 0; j--){
            if(t[j]== true && j + nums[j] >= i){
                t[i]= true;
                break;
            }
            }
        }
        return t[n-1];
    }
}