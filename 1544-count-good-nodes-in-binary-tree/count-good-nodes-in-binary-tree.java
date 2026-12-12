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
    static int res = 0;
    public static void SearchGood(TreeNode root, int max){
        if(root == null){
            return;
        }
        if(root.val >= max){
            res += 1;
            max = root.val;
        }
        SearchGood(root.left,max);
        SearchGood(root.right,max);
        return;
    }
    public int goodNodes(TreeNode root) {
        res = 0;
        SearchGood(root,root.val);
        return res;
    }
}