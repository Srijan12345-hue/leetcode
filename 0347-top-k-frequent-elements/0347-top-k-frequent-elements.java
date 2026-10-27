
import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();

        // Step 1: Count the frequency of each number
        for (int num : nums) {
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }

        // Step 2: Declare and initialize the buckets
        List<Integer>[] arr = new ArrayList[nums.length + 1];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = new ArrayList<>();
        }

        // Step 3: Place numbers into buckets by frequency
        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            int num = entry.getKey();
            int count = entry.getValue();

            arr[count].add(num);
        }

        // Step 4: Collect the k most frequent numbers
        int[] result = new int[k];
        int index = 0;

        for (int i = arr.length - 1; i >= 1 && index < k; i--) {
            for (int num : arr[i]) {
                result[index++] = num;

                if (index == k) {
                    break;
                }
            }
        }

        return result;
    }
}
