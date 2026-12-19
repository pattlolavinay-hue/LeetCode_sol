class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double sum = 0;
        for(int i=0; i<n; i++){
            double mx = nums[i], mn = nums[i];
            sum += (mx/mn);
            for(int j=i+1; j<n; j++){
                mx = Math.max(mx,(double)nums[j]);
                mn = Math.min(mn,(double)nums[j]);
                sum += mx/mn;
            }
        }
        return sum;
    }
}