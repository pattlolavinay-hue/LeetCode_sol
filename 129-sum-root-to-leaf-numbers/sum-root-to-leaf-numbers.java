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
    static int c = 0;
    public static void RLSum(TreeNode root, int n){
        if(root == null){
            return;
        }
        n = n*10+root.val;
        if(root.left == null && root.right == null) c += n;
        RLSum(root.left,n);
        RLSum(root.right,n);
        return;
    }
    public int sumNumbers(TreeNode root) {
        c = 0;
        RLSum(root,0);
        return c;
    }
}