
import java.util.*;

class Solution {
    public int minOperations(int[] nums, int k) {

        Set<Integer> st = new HashSet<>();

        for (int num : nums) {

            // We cannot increase values
            if (num < k) {
                return -1;
            }

            if (num > k) {
                st.add(num);
            }
        }

        return st.size();
    }
}
