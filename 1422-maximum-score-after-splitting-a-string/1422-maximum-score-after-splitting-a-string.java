class Solution {
    public int maxScore(String s) {
        int n = s.length();
        int max = Integer.MIN_VALUE;



        int zero = 0;
        int one = 0;

        for (int i = 0; i <= n - 2; i++) {

            if (s.charAt(i) == '0') {
                zero++;
            } else {
                one++;
            }

           

            max = Math.max(max, zero - one);
        }
        if(s.charAt(n-1)=='1'){
            one++;

        }

        return max+ one;
    }
}