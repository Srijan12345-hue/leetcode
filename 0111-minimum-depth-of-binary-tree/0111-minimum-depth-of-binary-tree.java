
class Solution {

    int solve(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int l = solve(root.left);
        int r = solve(root.right);

        // If left child doesn't exist
        if (root.left == null) {
            return 1 + r;
        }

        // If right child doesn't exist
        if (root.right == null) {
            return 1 + l;
        }

        return 1 + Math.min(l, r);
    }

    public int minDepth(TreeNode root) {
        return solve(root);
    }
}