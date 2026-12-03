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
    static int mx = Integer.MIN_VALUE;
    public int path(TreeNode root){
        if(root == null){
            return 0;
        }
        int l = path(root.left);
        int r = path(root.right);
        mx = Math.max(mx,l+r+root.val);
        return Math.max(Math.max(l,r)+root.val,0);
    }
    public int maxPathSum(TreeNode root) {
        mx = Integer.MIN_VALUE;
        path(root);
        return mx;
    }
}