
import java.util.*;

class Solution {
    void solve(String num, int target, int ind, long value,
               long prev, String path, List<String> ans) {

        // Base case
        if (ind == num.length()) {
            if (value == target) {
                ans.add(path);
            }
            return;
        }

        for (int i = ind; i < num.length(); i++) {
            if (i > ind && num.charAt(ind) == '0') {
                break;
            }

            long curr = Long.parseLong(num.substring(ind, i + 1));
            String part = num.substring(ind, i + 1);

            if (ind == 0) {
                solve(num, target, i + 1, curr, curr, part, ans);
            } else {
                solve(num, target, i + 1,
                      value + curr, curr, path + "+" + part, ans);

                solve(num, target, i + 1,
                      value - curr, -curr, path + "-" + part, ans);

                solve(num, target, i + 1,
                      value - prev + prev * curr,
                      prev * curr, path + "*" + part, ans);
            }
        }
    }

    public List<String> addOperators(String num, int target) {
        List<String> ans = new ArrayList<>();
        solve(num, target, 0, 0, 0, "", ans);
        return ans;
    }
}
