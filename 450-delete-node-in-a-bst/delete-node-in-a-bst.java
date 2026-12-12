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
    public static int findMin(TreeNode root){
        int min = Integer.MAX_VALUE;
        while(root != null){
            min = Math.min(min,root.val);
            root = root.left;
        }
        return min;
    }
    public static TreeNode deleteMin(TreeNode root) {
        if(root.left == null) {
            return root.right;
        }

        root.left = deleteMin(root.left);
        return root;
    }
    public static TreeNode Ndelete(TreeNode root, int k){
        if(root == null){
            return null;
        }
        if(root.left == null && root.right == null){
            return null;
        }else if(root.left == null){
            return root.right;
        }else if(root.right == null){
            return root.left;
        }else{
            k = findMin(root.right);
            root.val = k;
            root.right = deleteMin(root.right);
        }
        return root;
    }
    public static TreeNode SearchNode(TreeNode root, int key){
        if(root == null) return root;
        if(root.val == key){
            return Ndelete(root,key);
        }
        if(key > root.val)
            root.right = SearchNode(root.right, key);
        else
            root.left = SearchNode(root.left, key);
        return root;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        root = SearchNode(root,key);
        return root;
    }
}