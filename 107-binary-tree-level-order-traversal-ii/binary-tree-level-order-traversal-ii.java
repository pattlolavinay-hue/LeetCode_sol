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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> lst = new ArrayList<>();
        Deque<TreeNode> q = new ArrayDeque<>();
        if(root == null){
            return lst;
        }
        q.push(root);
        while(!q.isEmpty()){
            int s = q.size();
            List<Integer> arr = new ArrayList<>();
            for(int i=0; i<s; i++){
                TreeNode temp = q.pop();
                arr.add(temp.val);
                if(temp.left != null){
                    q.offer(temp.left);
                }if(temp.right != null){
                    q.offer(temp.right);
                }
            }
            lst.add(arr);
        }
        int i=0, j=lst.size()-1;
        while(i<j){
            Collections.swap(lst,i,j);
            i++;
            j--;
        }
        return lst;
    }
}