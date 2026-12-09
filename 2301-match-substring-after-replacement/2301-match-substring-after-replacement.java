class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        Map<Character, Set<Character>> st = new HashMap<>();

        for (char[] ch : mappings) {
            char c1 = ch[0];
            char c2 = ch[1];
            st.computeIfAbsent(c1, k -> new HashSet<>()).add(c2);
        }

        for (int i = 0; i <= n - m; i++) {
            boolean found = true;
            for (int j = 0; j < m; j++) {
                char c1 = s.charAt(i + j);
                char c2 = sub.charAt(j);

                if (c1 != c2 && (!st.containsKey(c2) || !st.get(c2).contains(c1))) {
                    found = false;
                    break;
                }
            }
            if (found) {
                return true;
            }
        }
        return false;
    }
}