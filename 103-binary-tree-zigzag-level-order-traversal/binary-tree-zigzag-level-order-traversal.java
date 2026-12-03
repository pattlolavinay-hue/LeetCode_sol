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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> lst = new ArrayList<>();
        Queue<TreeNode> q = new ArrayDeque<>();
        if(root == null){
            return lst;
        }
        q.offer(root);
        int f=0;
        while(!q.isEmpty()){
            int s = q.size();
            List<Integer> arr = new ArrayList<>();
            Stack<Integer> st = new Stack<>();
            for(int i=0; i<s; i++){
                TreeNode temp = q.poll();
                if(f==0){
                    arr.add(temp.val);
                }else{
                    st.push(temp.val);
                }
                if(temp.left != null){
                    q.offer(temp.left);
                }
                if(temp.right != null){
                    q.offer(temp.right);
                }
            }
            if(f==0){
                f=1;
            }else{
                while(!st.isEmpty()){
                    arr.add(st.pop());
                }
                f=0;
            }
            lst.add(arr);
        }
        return lst;
    }
}