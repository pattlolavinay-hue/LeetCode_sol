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
    List<Integer> lst1;
    List<Integer> lst2;
    public static void LeavesNode(TreeNode root, List<Integer> lst){
        if(root == null) return;
        if(root.left == null && root.right == null){
            lst.add(root.val);
            return;
        }
        LeavesNode(root.left,lst);
        LeavesNode(root.right,lst);
        return;
    }
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        lst1 = new ArrayList<>();
        LeavesNode(root1,lst1);
        lst2 = new ArrayList<>();
        LeavesNode(root2,lst2);
        if(lst1.size()!=lst2.size()){
            return false;
        }
        for(int i=0; i<lst1.size(); i++){
            if(!lst1.get(i).equals(lst2.get(i))){
                return false;
            }
        }
        return true;
    }
}