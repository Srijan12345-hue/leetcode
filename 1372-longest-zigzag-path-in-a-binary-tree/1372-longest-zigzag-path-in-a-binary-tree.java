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
    // declear Ans variable
    int maxpath=0;
    //recursion
    void solve(TreeNode root, int l, int r){
        // base case
        if(root== null){
            return;
        }
        //change the result value

        maxpath= Math.max(maxpath,Math.max( l, r));

        // recursion called
        solve(root.left, r+1, 0);
        solve(root.right, 0, l+1);
    }
    public int longestZigZag(TreeNode root) {
        // in this problem we have to use recursion
        // recurion called
        solve(root,0,0);
        return maxpath;     
    }
}