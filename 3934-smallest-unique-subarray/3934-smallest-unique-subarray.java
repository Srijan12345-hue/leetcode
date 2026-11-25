
class Solution {
    private static final long mod = 1_000_000_007L;

    private long power(long b, int exp) {
        long result = 1;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * b) % mod;
            }

            b = (b * b) % mod;
            exp >>= 1;
        }

        return result;
    }

    private boolean check(int[] arr, int m, long base) {
        int n = arr.length;

        long p = power(base, m - 1);
        long hash = 0;

        Map<Long, Integer> mp = new HashMap<>();

        int i = 0;

        for (int j = 0; j < n; j++) {

            hash = (hash * base + arr[j]) % mod;

            if (j - i + 1 == m) {

                mp.put(hash, mp.getOrDefault(hash, 0) + 1);

                hash = (hash - (p * arr[i]) % mod + mod) % mod;

                i++;
            }
        }

        for (int count : mp.values()) {
            if (count == 1) {
                return true;
            }
        }

        return false;
    }

    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;

        long base = Arrays.stream(nums).max().getAsInt() + 1L;

        int left = 1;
        int right = n;
        int result = n;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (check(nums, mid, base)) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return result;
    }
}
