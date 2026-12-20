/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    List<TreeNode> lst;
    public boolean CheckList(TreeNode root, TreeNode temp){
        if(root == null){
            return false;
        }
        if(root == temp || CheckList(root.left,temp) || CheckList(root.right,temp)){
            lst.add(root);
            return true;
        }
        return false;
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> lst1 = new ArrayList<>();
        List<TreeNode> lst2 = new ArrayList<>();
        lst = new ArrayList<>();
        CheckList(root,p);
        lst1 = lst;
        lst = new ArrayList<>();
        CheckList(root,q);
        lst2 = lst;
        for(int i=0; i<lst1.size(); i++){
            TreeNode t = lst1.get(i);
            System.out.print(t.val+" ");
        }
        System.out.println();
        for(int i=0; i<lst2.size(); i++){
            TreeNode t = lst2.get(i);
            System.out.print(t.val+" ");
        }
        int n = lst1.size();
        int m = lst2.size();
        int i=n-1, j=m-1;
        TreeNode ans = root;
        while(i>=0 && j>=0){
            if(lst1.get(i) == lst2.get(j)){
                ans = lst1.get(i);
            }
            i--; 
            j--;
        }
        return ans;
    }
}