
import java.util.*;

class Solution {
    public String maximumOddBinaryNumber(String s) {
        int n = s.length();

        char[] ch = new char[n];
        Arrays.fill(ch, '0');

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                count++;
            }
        }

        int j = 0;

        while (count > 1) {
            ch[j] = '1';
            count--;
            j++;
        }

        ch[n - 1] = '1';

        return new String(ch);
    }
}
