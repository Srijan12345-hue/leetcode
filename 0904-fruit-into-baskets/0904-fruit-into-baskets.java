
import java.util.*;

class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> mp = new HashMap<>();

        int l = 0;
        int len = 0;

        for (int r = 0; r < fruits.length; r++) {
            mp.put(fruits[r], mp.getOrDefault(fruits[r], 0) + 1);

            while (mp.size() > 2) {
                int x = fruits[l];

                mp.put(x, mp.get(x) - 1);

                if (mp.get(x) == 0) {
                    mp.remove(x);
                }

                l++;
            }

            len = Math.max(len, r - l + 1);
        }

        return len;
    }
}
