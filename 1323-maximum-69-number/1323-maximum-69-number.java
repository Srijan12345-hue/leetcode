class Solution {
    public int maximum69Number (int num) {
        int pv=0;
        int pv6=-1;

        int n= num;

        while(n > 0){
            int digit= n% 10;
            if(digit== 6){
                pv6=pv;
            }

            n /= 10;

            pv ++;
        }

        if(pv6== -1){
            return num;
        }
        return num + 3 * (int)Math.pow(10, pv6);
    }
}