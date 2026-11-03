
class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        if (n == 0) return true;

        int x = flowerbed.length;
        int i = 0;

        while (i < x) {

            if (flowerbed[i] == 1) {
                i = i + 2;
            }

            else if (flowerbed[i] == 0) {

                boolean left = (i == 0 || flowerbed[i - 1] == 0);
                boolean right = (i == x - 1 || flowerbed[i + 1] == 0);

                if (left && right) {

                    flowerbed[i] = 1;
                    n--;

                    if (n == 0) {
                        return true;
                    }

                    i += 2;
                }
                else {
                    i++;
                }
            }
        }

        return false;
    }
}
