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
    public static void check(TreeNode root, List<Integer> pq){
        if(root == null) return;
        check(root.left,pq);
        pq.add(root.val);
        check(root.right,pq);
        return;
    }
    public int getMinimumDifference(TreeNode root) {
        List<Integer> pq = new ArrayList<>();
        check(root,pq);
        int min = Integer.MAX_VALUE;
        for(int i=0; i<pq.size()-1; i++){
            min = Math.min(min,Math.abs(pq.get(i)-pq.get(i+1)));
        }
        return min;
    }
}