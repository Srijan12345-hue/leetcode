class Solution {

    private int getnext(int [][] arr, int i , int n, int target){
        int l=i;
        int r=n-1;
        int ans=n;
        while(l<= r){
            int mid= l + (r -l)/2;
            if(arr[mid][0] >= target){
                ans= mid;
                r= mid -1;
            }
            else if( arr[mid][0] < target){
                l=  mid +1;
            }
        }
        return ans;


    }
    private int solve(int[][] arr, int i,int n, int [] dp){

        if(i >= n) return dp[i]=0;

        if(dp[i] != -1){
            return dp[i];
        }
        int next= getnext(arr, i+1, n,arr[i][1]);
        int take=arr[i][2]+ solve(arr, next, n, dp);
        int skip= solve(arr, i+1, n , dp);

        return dp[i]=Math.max(take, skip);
    }
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n= startTime.length;

        int[][] arr= new int[n][3];

        for(int i=0; i< n; i++){
            arr[i][0]=startTime[i];
            arr[i][1]= endTime[i];
            arr[i][2]= profit[i];
        }

        Arrays.sort( arr,(a,b) -> Integer.compare( a[0], b[0]));
        int[] dp= new int[n+1];
        Arrays.fill(dp, -1);
        return solve( arr, 0, n, dp);
    }
}