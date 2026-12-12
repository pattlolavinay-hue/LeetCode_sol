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
    public static void TargetPath(TreeNode root, long ts, long cs){
        if(root==null){
            return;
        }
        cs += root.val;
        if(cs == ts) c++;
        TargetPath(root.left,ts,cs);
        TargetPath(root.right,ts,cs);
        return;
    }
    public static void solve(TreeNode root, long ts){
        if(root == null) return;
        TargetPath(root, ts, 0);
        solve(root.left,ts);
        solve(root.right,ts);
        return;
    }
    public int pathSum(TreeNode root, int targetSum) {
        c = 0;
        long ts = targetSum;
        solve(root,ts);
        return c;
    }
}