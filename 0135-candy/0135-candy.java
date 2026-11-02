
class Solution {
    public int candy(int[] ratings) {

        int n = ratings.length;
        int candy = n;
        int i = 1;

        while (i < n) {

            if (ratings[i] == ratings[i - 1]) {
                i++;
                continue;
            }

            // Increasing slope
            int peak = 0;

            while (i < n && ratings[i] > ratings[i - 1]) {
                peak++;
                candy += peak;
                i++;
            }

            // Decreasing slope
            int dip = 0;

            while (i < n && ratings[i] < ratings[i - 1]) {
                dip++;
                candy += dip;
                i++;
            }

            // Remove the extra candy counted at peak
            candy -= Math.min(peak, dip);
        }

        return candy;
    }
}
