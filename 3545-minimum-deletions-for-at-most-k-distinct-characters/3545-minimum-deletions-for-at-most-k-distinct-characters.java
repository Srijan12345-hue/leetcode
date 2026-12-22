class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        if (map.size() <= k)
            return 0;

        List<Integer> freq = new ArrayList<>(map.values());

        Collections.sort(freq);

        int ans = 0;

        int remove = map.size() - k;

        for (int i = 0; i < remove; i++) {
            ans += freq.get(i);
        }

        return ans;
    }
}