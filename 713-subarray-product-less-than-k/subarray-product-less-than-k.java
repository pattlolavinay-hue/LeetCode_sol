class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n = nums.length;
        int c = 0, pro = 1;
        for(int i=0; i<n; i++){
            pro = 1;
            for(int j=i; j<n; j++){
                pro *= nums[j];
                if(pro<k) c++;
                else{
                    break;
                }
            }
        }
        return c;
    }
}