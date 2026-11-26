
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        List<Integer> ans = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n; i++) {

            int num = Math.abs(nums[i]);
            int idx = num - 1;

            nums[idx] = -Math.abs(nums[idx]);
        }

        for (int j = 0; j < n; j++) {
            if (nums[j] > 0) {
                ans.add(j + 1);
            }
        }

        return ans;
    }
}
