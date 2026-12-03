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
    public static void Traversal(TreeNode root, List<Integer> lst){
        if(root == null){
            return;
        }
        Traversal(root.left,lst);
        Traversal(root.right,lst);
        lst.add(root.val);
    }
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> lst = new ArrayList<>();
        Traversal(root,lst);
        return lst;
    }
}