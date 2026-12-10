class Solution {
    int idx;

    TreeNode solve(int[] in, int[] p, int start, int end) {
        if (start > end) {
            return null;
        }

        int val = p[idx];
        TreeNode root = new TreeNode(val);

        int i = start;
        for (; i <= end; i++) {
            if (in[i] == val) {
                break;
            }
        }
        idx--;

        root.right = solve(in, p, i + 1, end);
        root.left = solve(in, p, start, i - 1);

        return root;
    }

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = inorder.length;
        idx = n - 1;
        return solve(inorder, postorder, 0, n - 1);
    }
}