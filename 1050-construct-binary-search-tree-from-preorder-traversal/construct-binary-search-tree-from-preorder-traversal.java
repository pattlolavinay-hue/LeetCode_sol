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
    public static TreeNode Construct(TreeNode root, int k){
        if(root == null){
            return new TreeNode(k);
        }
        if(k>root.val){
            root.right = Construct(root.right,k);
        }else{
            root.left = Construct(root.left,k);
        }
        return root;
    }
    public TreeNode bstFromPreorder(int[] preorder) {
        int n = preorder.length;
        TreeNode root = null;
        for(int i=0; i<n; i++){
            root = Construct(root,preorder[i]);
        }
        return root;
    }
}