class Solution {
    public int flipLights(int n, int presses) {
        int m= Math.min(n, 3);
        if(presses==0){
            return 1;
        }
        if(presses==1){
            int [] arr={ 2, 3, 4};
            return arr[m-1];

        }
        else if(presses==2){
            int [] arr={ 2,4,7};
            return arr[m-1];

        }
        int [] arr={2,4,8};
        return arr[m-1];
       
        
    }
}