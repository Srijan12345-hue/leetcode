class Solution {
    public int minLights(int[] lights) {
        int n= lights.length;
        int [] diff= new int[n];
        Arrays.fill(diff, 0);
        for(int i=0; i < n; i++){
            if(lights[i] > 0){
                int l=Math.max(0, i- lights[i]);
                int r= Math.min(n-1, i+ lights[i]);
                 diff[l] +=1;

                 if(r +1 < n){
                    diff[r+1] -=1;
                 }
            }
        }

        int count=0;
        int cumsum= 0;
         for(int i=0; i< n; i++){
            cumsum += diff[i];
             if(cumsum==0){
                count ++;

                cumsum += 1;
                 int R= Math.min(n-1, i+2);
                 if(R+1 < n){
                    diff[R+1]-=1;

                 }
             }
         }
         return count;
    }
}