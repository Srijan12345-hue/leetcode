
import java.util.*;

class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        String[] result = new String[n];

        int max = Arrays.stream(score).max().getAsInt();

        int[] scoreplayer = new int[max + 1];
        Arrays.fill(scoreplayer, -1);

        for (int i = 0; i < n; i++) {
            scoreplayer[score[i]] = i;
        }

        int rank = 1;

        for (int i = max; i >= 0; i--) {
            if (scoreplayer[i] != -1) {
                int ath = scoreplayer[i];

                if (rank == 1) {
                    result[ath] = "Gold Medal";
                } else if (rank == 2) {
                    result[ath] = "Silver Medal";
                } else if (rank == 3) {
                    result[ath] = "Bronze Medal";
                } else {
                    result[ath] = String.valueOf(rank);
                }

                rank++;
            }
        }

        return result;
    }
}
