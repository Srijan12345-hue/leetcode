class Solution {
    public int minimumAddedCoins(int[] coins, int target) {
        // here in this problem we have to return min coins to addd to satisfy the target
        int abailable=0;
        int add=0;
        Arrays.sort(coins);
         for (int coin : coins){
            while( coin > abailable +1){
                add ++;
            int newcoin= abailable +1;
            abailable+= newcoin;
            if(abailable >= target) return add;

            }
            abailable += coin;
            if(abailable >= target) return add;

         }
         while(abailable < target){
            add++;
             int newcoin= abailable +1;
            abailable+= newcoin;
         }
         return add;
    }
}