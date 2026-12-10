
class Solution {
    public int countPairs(int[] nums, int k) {

        Map<Integer, Set<Integer>> mp = new HashMap<>();

        int n = nums.length;
        int result = 0;

        // Group indices by value
        for (int i = 0; i < n; i++) {
            mp.computeIfAbsent(nums[i], x -> new HashSet<>()).add(i);
        }

        // Find all divisors of k
        Set<Integer> st = new HashSet<>();

        for (int i = 1; i * i <= k; i++) {
            if (k % i == 0) {
                st.add(i);
                st.add(k / i);
            }
        }

        // Process each group
        for (Map.Entry<Integer, Set<Integer>> row : mp.entrySet()) {

            Map<Integer, Integer> mc = new HashMap<>();

            Set<Integer> ind = row.getValue();

            for (int m : ind) {

                int gcd = GCD(k, m);
                int j = k / gcd;

                result += mc.getOrDefault(j, 0);

                for (int f : st) {
                    if (m % f == 0) {
                        mc.put(f, mc.getOrDefault(f, 0) + 1);
                    }
                }
            }
        }

        return result;
    }

    private int GCD(int a, int b) {
        if (b == 0) return a;
        return GCD(b, a % b);
    }
}
