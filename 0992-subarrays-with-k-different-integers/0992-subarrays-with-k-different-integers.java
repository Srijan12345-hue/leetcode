
import java.util.*;

class Solution {
    int funk(int[] arr, int k) {
        if (k < 0) return 0;

        int r = 0;
        int l = 0;
        int cnt = 0;

        Map<Integer, Integer> mp = new HashMap<>();

        while (r < arr.length) {
            mp.put(arr[r], mp.getOrDefault(arr[r], 0) + 1);

            while (mp.size() > k) {
                mp.put(arr[l], mp.get(arr[l]) - 1);

                if (mp.get(arr[l]) == 0) {
                    mp.remove(arr[l]);
                }

                l++;
            }

            cnt += r - l + 1;
            r++;
        }

        return cnt;
    }

    public int subarraysWithKDistinct(int[] nums, int k) {
        return funk(nums, k) - funk(nums, k - 1);
    }
}
