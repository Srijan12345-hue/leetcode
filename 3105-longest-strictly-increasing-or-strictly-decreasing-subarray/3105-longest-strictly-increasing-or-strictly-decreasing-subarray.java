class Solution {
    public int longestMonotonicSubarray(int[] arr) {
        int n= arr.length;
        int inc=1;
        int dec=1;
        int result=1;
        for(int i=0; i < n-1; i++){
            if(arr[i] < arr[i+1]){
                inc++;
                dec=1;
                result= Math.max(result, inc);
            }
            else if(arr[i] > arr[i+1]){
                inc=1;
                dec++;
                result= Math.max(result, dec);
            }
            else{
                inc =1;
                dec=1;
            }
        }
        return result;
    }
}