class Solution {
    public int findDuplicate(int[] nums) {
        int ans=0;
        Set<Integer> set=new HashSet<>();
        for(int num : nums){
            if(!set.contains(num)){
                set.add(num);
            }
            else {
                ans= num;
            }
        }
        return ans;
    }
}