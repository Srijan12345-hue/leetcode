class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans= new ArrayList<>();
        Map<Integer, String> map= new HashMap<>();
        map.put(2, "abc");
        map.put(3, "def");
        map.put(4, "ghi");
        map.put(5, "jkl");
        map.put(6, "mno");
        map.put(7, "pqrs");
        map.put(8, "tuv");
        map.put(9, "wxyz");

        solve(digits,0,"",map,ans);
        return ans;
    }
    public void solve(String dig, int ind, String curr, Map<Integer,String> map, List<String> ans){
        if(ind== dig.length()){
            ans.add(curr);
            return;
        }
        int d=dig.charAt(ind)-'0';
        char[] c=map.get(d).toCharArray();
        for(int i=0; i<c.length; i++){
            solve(dig, ind+1, curr+ c[i], map, ans);


        }
    }
}