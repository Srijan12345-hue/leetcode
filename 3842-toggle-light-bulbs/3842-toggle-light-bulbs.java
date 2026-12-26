class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // create the  booleaan array intialize with false
        // there were 1 to 100 blub;
        boolean [] on= new boolean[101];
        Arrays.fill(on, false);
        //traverse the bulb list and fill the on array
        for(int i=0; i< bulbs.size(); i++){
            on[bulbs.get(i)]= on[bulbs.get(i)] == false ? true: false;

        }
        List<Integer> ans= new ArrayList<>();
        for(int j=1; j< 101; j++){
            if(on[j]== true){
                ans.add(j);
            }
        }
        return ans;
    }
}