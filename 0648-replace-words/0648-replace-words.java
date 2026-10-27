class Solution {
    String findroot( String word , Set<String> st){
        for(int  i=1; i<= word.length() ; i++){
            String s= word.substring(0, i);
            if(st.contains(s)){
                return s;
            }
        }
        return word;
    }
    public String replaceWords(List<String> dictionary, String sentence) {
        Set<String> st= new HashSet<>(dictionary);
        StringBuilder result= new StringBuilder();
        String[] arr= sentence.split(" ");

         for(String word : arr){
            result.append(findroot(word, st)).append(" ");

         }
         return result.toString().trim();
    }
}