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
    static int pos = 0;
    public static TreeNode Construct(int[] post, int l, int h,HashMap<Integer,Integer> hm){
        if(l>h){
            return null;
        }
        TreeNode root = new TreeNode(post[pos]);
        int idx = hm.get(post[pos]);
        pos -= 1;
        root.right = Construct(post,idx+1,h,hm);
        root.left = Construct(post,l,idx-1,hm);
        return root;
    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = inorder.length;
        TreeNode root = null;
        pos = n-1;
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0; i<n; i++){
            hm.put(inorder[i],i);
        }
        root = Construct(postorder,0,n-1,hm);
        return root;
    }
}