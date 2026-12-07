
class Solution {

    int idx = 0;

    TreeNode solve(int[] p, int[] in, int start, int end) {

        if (start > end) {
            return null;
        }

        int val = p[idx++];
        TreeNode root = new TreeNode(val);

        int i = start;

        for (; i <= end; i++) {
            if (in[i] == val) {
                break;
            }
        }

        root.left = solve(p, in, start, i - 1);
        root.right = solve(p, in, i + 1, end);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        idx = 0;
        int n = preorder.length;

        return solve(preorder, inorder, 0, n - 1);
    }
}