
class Solution {
    public String breakPalindrome(String palindrome) {

        int n = palindrome.length();

        if (n == 1) {
            return "";
        }

        StringBuilder ans = new StringBuilder(palindrome);

        // Check only the first half
        for (int i = 0; i < n / 2; i++) {

            if (ans.charAt(i) != 'a') {
                ans.setCharAt(i, 'a');
                return ans.toString();
            }
        }

        // If all characters in the first half are 'a'
        ans.setCharAt(n - 1, 'b');

        return ans.toString();
    }
}
