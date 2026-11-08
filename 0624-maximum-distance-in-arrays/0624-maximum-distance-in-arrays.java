
class Solution {
    public int maxDistance(List<List<Integer>> arrays) {

        int n = arrays.size();

        int min_value = arrays.get(0).get(0);

        int max_value = arrays.get(0).get(
            arrays.get(0).size() - 1
        );

        int ans = 0;

        for (int i = 1; i < n; i++) {

            int curr_min = arrays.get(i).get(0);

            int curr_max = arrays.get(i).get(
                arrays.get(i).size() - 1
            );

            // Compare current array with previous arrays
            ans = Math.max(ans, curr_max - min_value);

            ans = Math.max(ans, max_value - curr_min);

            // Update global minimum and maximum
            min_value = Math.min(min_value, curr_min);

            max_value = Math.max(max_value, curr_max);
        }

        return ans;
    }
}
