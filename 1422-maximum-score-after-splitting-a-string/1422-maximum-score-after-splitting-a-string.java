class Solution {
    public int maxScore(String s) {
        int n= s.length();
        int  max= Integer.MIN_VALUE;


        for(int i=0; i<= n-2; i++){
            // from 0 to i count of zeros

            int count_zeros=0;
            for(int j=0; j<= i; j++){
                if(s.charAt(j)== '0'){
                    count_zeros ++;
                }
            }
            // from i to n count of one\

            int count_ones=0;
            for(int k= i+1; k< n; k++){
                if(s.charAt(k)=='1'){
                    count_ones ++;
                }
            }
            max= Math.max(max, count_zeros+ count_ones);


        }
        return max;
    }
}