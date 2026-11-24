
class Solution {

    int res = 0;

    int solve(TreeNode curr) {
        if (curr == null) {
            return 0;
        }

        int left = solve(curr.left);
        int right = solve(curr.right);

        res = Math.max(res, left + right);

        return Math.max(left, right) + 1;
    }

    public int diameterOfBinaryTree(TreeNode root) {

        solve(root);

        return res;
    }
}