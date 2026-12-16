class node{
    node c[];
    node(){
        c = new node[2];
    }
}
class Solution {
    public static int checkBit(int a, int j){
        return (a & (1<<j))!=0 ? 1 : 0;
    }
    public static void Insert(node root, int k){
        for(int i=30; i>=0; i--){
            int b = checkBit(k,i);
            if(root.c[b] == null){
                root.c[b] = new node();
            }
            root = root.c[b];
        }
        return;
    }
    public static int Solve(node root, int k){
        int ans = 0;
        for(int i=30; i>=0; i--){
            int b = checkBit(k,i);
            int req = b ^ 1;
            if(root.c[req] != null){
                ans += (1<<i);
                root = root.c[req];
            }else{
                root = root.c[b];
            }
        }
        return ans;
    }
    public int findMaximumXOR(int[] nums) {
        int n = nums.length;
        int max = 0;
        node root = new node();
        for(int i=0; i<n; i++){
            Insert(root, nums[i]);
        }
        for(int i=0; i<n; i++){
            int b = Solve(root,nums[i]);
            max = Math.max(max,b);
        }
        return max;
    }
}