class Solution {
    public long extremumRatioSum(int[] nums) {
        long a = 0, b = 0;
        for(int i=0; i<nums.length; i++){
            if(i>0 && nums[i]==nums[i-1]){
                b++;
            }else{
                b = 1;
            }
            a += b;
        }
        return a;
    }
}