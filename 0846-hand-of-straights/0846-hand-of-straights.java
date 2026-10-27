
import java.util.*;

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;

        if (n % groupSize != 0) {
            return false;
        }

        TreeMap<Integer, Integer> mp = new TreeMap<>();

        // Count the frequency of each card
        for (int card : hand) {
            mp.put(card, mp.getOrDefault(card, 0) + 1);
        }

        // Start each group with the smallest available card
        while (!mp.isEmpty()) {
            int curr = mp.firstKey();

            // Try to form a consecutive group
            for (int i = 0; i < groupSize; i++) {
                int card = curr + i;

                if (!mp.containsKey(card)) {
                    return false;
                }

                int count = mp.get(card);

                if (count == 1) {
                    mp.remove(card);
                } else {
                    mp.put(card, count - 1);
                }
            }
        }

        return true;
    }
}
