class Solution {
    public int[] applyOperations(int[] nums) {
        int n = nums.length;
        int i=0,j=0;
        while(i<n-1){
            if(nums[i]==nums[i+1]){
                nums[i] = nums[i]*2;
                nums[i+1] = 0;
                i += 2;
            }else{
                i++;
            }
        }
        if(nums[n-2]==nums[n-1]){
            nums[n-2] = nums[n-2]*2;
            nums[n-1] = 0;
        }
        i=0;j=i+1;
        while(i<n && j<n){
            while(i<n && nums[i]!=0){
                i++;
            }
            j = i+1;
            while(j<n && nums[j]==0){
                j++;
            }
            if(i<n && j<n){
                nums[i] = nums[j];
                nums[j]=0;
            }
        }
        return nums;
    }
}