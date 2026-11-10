
class Solution {
    public int maximumSwap(int num) {

        String s = Integer.toString(num);

        int n = s.length();

        int[] maxright = new int[10];
        Arrays.fill(maxright, -1);

        // Step 1: Store the last occurrence of each digit
        for (int i = 0; i < n; i++) {
            int digit = s.charAt(i) - '0';
            maxright[digit] = i;
        }

        // Step 2: Find the first digit that can be improved
        char[] arr = s.toCharArray();

        for (int i = 0; i < n; i++) {

            int currdigit = arr[i] - '0';

            // Check for a larger digit, starting from 9
            for (int digit = 9; digit > currdigit; digit--) {

                if (maxright[digit] > i) {

                    // Swap
                    char temp = arr[i];
                    arr[i] = arr[maxright[digit]];
                    arr[maxright[digit]] = temp;

                    return Integer.parseInt(new String(arr));
                }
            }
        }

        return num;
    }
}
