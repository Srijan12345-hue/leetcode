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
    int solve(TreeNode curr){
        if(curr== null){
            return 0;
        }
        int left= solve(curr.left);
        int right= solve(curr.right);
        int depth= 1+ Math.max(left, right);
        return depth;
    }
    public int maxDepth(TreeNode root) {
        return solve(root);
        
    }
}