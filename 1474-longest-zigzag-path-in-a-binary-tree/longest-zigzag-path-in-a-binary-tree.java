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
    static int mx = 0;
    public static void zigzag(TreeNode root, int f,int c){
        if(root == null){
            return;
        }
        mx = Math.max(mx,Math.max(f,c));
        zigzag(root.left,0,f+1);
        zigzag(root.right,c+1,0);
        return;
    }
    public int longestZigZag(TreeNode root) {
        mx = 0;
        zigzag(root,0,0);
        return mx;
    }
}