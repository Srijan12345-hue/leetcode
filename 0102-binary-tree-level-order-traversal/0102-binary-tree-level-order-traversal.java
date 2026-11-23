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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> qu = new LinkedList<>();
        List<List<Integer>> lt = new LinkedList<>();

        if (root == null) return lt;

        qu.offer(root);

        while (!qu.isEmpty()) {
            int num = qu.size();
            List<Integer> ans = new LinkedList<>();

            for (int i = 0; i < num; i++) {
                TreeNode curr = qu.poll();

                if (curr.left != null)
                    qu.offer(curr.left);

                if (curr.right != null)
                    qu.offer(curr.right);

                ans.add(curr.val);
            }

            lt.add(ans);
        }

        return lt;
    }
}
