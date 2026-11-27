class Solution {
    int [][] dp;
     int solve(int n,int [][] items, int[] copies, int budjet, int minprice){
        // base case
        if(n==0){
            return budjet/ minprice;
        }
        if(dp[n][budjet]!=0){
            return dp[n][budjet];
        }

        int take=0;
        int skip=0;
        int price= items[n-1][1];

        // take the item
        if(price <= budjet){
            take= 1 + copies[n-1] + solve(n-1, items, copies, budjet - price, minprice) ;
        }

        //skip the item
        skip= solve( n-1,  items,  copies, budjet, minprice );

        // return result
         return dp[n][budjet]=Math.max(take, skip);
     }
    public int maximumSaleItems(int[][] items, int budget) {
        // at first we have to precalculate the copies array
        int n= items.length;
        int [] copies= new int [n] ;
        int minp= Integer.  MAX_VALUE;

        for(int i=0; i< n; i++){
            minp=Math.min(minp, items[i][1]);
            int copy=0;
            for(int j=0; j<n; j++){
                if(i== j){
                    continue;
                }

                if(items[j][0] % items[i][0]== 0){
                    copy ++;
                }
            }

                copies[i]=copy;
        } 
        dp= new int[n+1][budget + 1];
        for(int [] row : dp){
            Arrays.fill(row,0);
        }
        return solve( n, items, copies, budget, minp);      
    }
}