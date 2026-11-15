class Solution {
    public int numOfSubarrays(int[] arr) {
        // here in this problem we have to return number of sub array with odd sum
        // brute force approach we cannot use as its timecomplexity is o(n^3)
        //in the better approach we can reduce tine omplexcity to o(n^2) using sum variable
        // so we have to use o(n) soluetion to match the requrement of this problem
        // that is why we have to use prefix sum array
        // to store each element sum with the prev element sum
        long mod=1_000_000_007;
        int n= arr.length;
         int [] presum= new int[n];
         presum[0]= arr[0];

         // fill the presum array
         for(int i=1; i<n; i++){
            presum[i]= presum[i-1] + arr[i];
         }

         long ans=0;
         int odd=0;
         int even =1;

         // then taraverse the presum array
         for(int i=0; i<n; i++){
            if(presum[i] %2==0){
                ans = (ans + odd)%mod;
                even++; 
            }else{
                ans = (ans + even)%mod;
                odd++;
            }
         }
         return (int)ans;
    }
}