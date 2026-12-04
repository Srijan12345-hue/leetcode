/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isCousins(TreeNode root, int x, int y) {

        if (root == null) return false;

        Queue<TreeNode> qu = new LinkedList<>();
        qu.offer(root);

        while (!qu.isEmpty()) {

            int size = qu.size();

            boolean foundX = false;
            boolean foundY = false;

            for (int i = 0; i < size; i++) {

                TreeNode curr = qu.poll();

                // Check whether both nodes have the same parent
                if (curr.left != null && curr.right != null) {
                    if ((curr.left.val == x && curr.right.val == y) ||
                        (curr.left.val == y && curr.right.val == x)) {
                        return false;
                    }
                }

                if (curr.val == x) foundX = true;
                if (curr.val == y) foundY = true;

                if (curr.left != null) {
                    qu.offer(curr.left);
                }

                if (curr.right != null) {
                    qu.offer(curr.right);
                }
            }

            if (foundX && foundY) return true;

            if (foundX || foundY) return false;
        }

        return false;
    }
}
