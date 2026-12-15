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
class pairs{
    TreeNode node;
    int pos;
    pairs(TreeNode node, int pos){
        this.node = node;
        this.pos = pos;
    }
}
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        int ans = 0;
        Queue<pairs> q = new ArrayDeque<>();
        q.offer(new pairs(root,0));
        while(!q.isEmpty()){
            int n = q.size();
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            for(int i=0; i<n; i++){
                pairs p = q.poll();
                TreeNode temp = p.node;
                int pos1 = p.pos;
                min = Math.min(min,pos1);
                max = Math.max(max,pos1);
                if(temp.left != null){
                    q.offer(new pairs(temp.left,2*pos1+1));
                }
                if(temp.right != null){
                    q.offer(new pairs(temp.right,2*pos1+2));
                }
            }
            ans = Math.max(ans,max-min+1);
        }
        return ans;
    }
}