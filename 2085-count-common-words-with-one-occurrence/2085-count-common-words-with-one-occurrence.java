class Solution {
    public int countWords(String[] words1, String[] words2) {
        int n= words1.length;
        int m= words2.length;

        HashMap<String,Integer> mp1= new HashMap<>();
         HashMap<String,Integer> mp2= new HashMap<>();
          for( String s : words1){
            mp1.put(s, mp1.getOrDefault(s,0)+1);
          }
               for( String s : words2){
            mp2.put(s, mp2.getOrDefault(s,0)+1);
          }
          int count=0;
    for (String s : words1) {
            if (mp1.get(s) == 1 && mp2.getOrDefault(s, 0) == 1) {
                count++;
                mp1.put(s, 0); // to avoid counting same word again
            }
        }

          return count;
          
    }
}