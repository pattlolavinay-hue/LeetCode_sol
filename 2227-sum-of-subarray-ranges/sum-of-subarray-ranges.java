class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long r = 0;
        for(int i=0; i<n; i++){
            long mn = nums[i], mx = nums[i];
            for(int j=i+1; j<n; j++){
                mn = Math.min(mn,nums[j]);
                mx = Math.max(mx,nums[j]);
                r += mx-mn;
            }
        }
        return r;
    }
}