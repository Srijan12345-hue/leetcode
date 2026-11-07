class Solution {
    public int minDeletions(String s) {
        int [] freq= new int[26];
         char [] ch= s. toCharArray();
         for(char c : ch){
            freq[c -'a']++;
         }
         Set<Integer> st= new HashSet<>();
         int ans=0;

         for(int f : freq){
            while(f > 0 && st.contains(f)){
                f--;
                ans ++;
            }
            if(f >0){
                st.add(f);
            }
         }
         return ans;
    }
}