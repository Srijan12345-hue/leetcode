class Solution {
     static final long MOD = 1_000_000_007;

    public int countGoodNumbers(long n) {
        // it is the number of digit of the number n;
        // there are even index= (n+1)/2
        // there are odd index =n/2;
        // there even numbers are 0,2,4,6,8
        // odd number is given 2,3 5,7
        
       long ans= power(5,(n+1)/2)* power(4, n/2)% MOD;
        return(int) ans;
        
    }
    public long power(long a, long b){
         long ans=1;
        while(b != 0){
            if(b% 2==1){
                ans=(ans*a)%MOD;
                b-=1;
            }
            else{
                a=( a*a)%   MOD;
                b/=2;
            }
        }
        return ans;
    }
}