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
    public static TreeNode InvertBST(TreeNode root){
        if(root == null){
            return null;
        }
        if(root.left != null && root.right != null){
            TreeNode r = root.left;
            root.left = root.right;
            root.right = r;
        }else if(root.left != null && root.right == null){
            root.right = root.left;
            root.left = null;
        }else{
            root.left = root.right;
            root.right = null;
        }
        InvertBST(root.left);
        InvertBST(root.right);
        return root;
    }
    public TreeNode invertTree(TreeNode root) {
        TreeNode ptr = null;
        ptr = InvertBST(root);
        return ptr;
    }
}