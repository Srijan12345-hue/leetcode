class Solution {
    public String kthDistinct(String[] arr, int k) {
        // we first declear a hashMap to storethe freqency of the string of the array
        //then  count the distinct count snd return that sttring when k==0;
        int n= arr.length;
        
        HashMap<String, Integer> mp= new HashMap<>();
        for(int i=0; i<n; i++   ){
            mp.put(arr[i],mp.getOrDefault(arr[i], 0)+1);
        }
        for (int i=0; i<n; i++){
            if(mp.get(arr[i])==1){
                k--;
            
             if(k==0){
                return arr[i];
             }
            }
        }
        return "";
    }
}