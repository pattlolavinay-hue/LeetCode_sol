class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int pre[] = new int[n];
        int suf[] = new int[n];
        pre[0] = nums[0];
        suf[n-1] = nums[n-1];
        for(int i=1; i<n; i++){
            pre[i] = pre[i-1]+nums[i];
        }
        for(int i=n-2; i>=0; i--){
            suf[i] = suf[i+1]+nums[i];
        }
        int sum = pre[n-1];
        for(int i=0; i<n; i++){
            if(i==0 || i==n-1){
                if(sum-nums[i] == 0) return i;
            }else{
                if(pre[i-1]==sum-pre[i]) return i;
            }
        }
        return -1;
    }
}