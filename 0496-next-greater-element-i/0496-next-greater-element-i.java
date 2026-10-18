class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st= new Stack<>();
        Map<Integer, Integer> map= new HashMap<>();
        // traverse the nums2 form to start
        for(int i= nums2.length - 1; i >=0; i--){
            int curr= nums2[i];

        while(!st.isEmpty() && st.peek() <= curr){
            st.pop();
        }
        if(st.isEmpty()){
            map.put(curr, -1);
        }else{
            map.put(curr, st.peek());
        }
        st.push(curr);

        }

        int n= nums1.length;
        int[] ans= new int[n];
        for(int i=0; i< n; i++){
            ans[i]=map.get(nums1[i]);



        }
        return ans;
    }
}