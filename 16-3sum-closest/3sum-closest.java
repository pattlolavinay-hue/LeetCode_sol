class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        int k = nums[0]+nums[1]+nums[2];
        for(int i=0; i<n-2; i++){
            int l=i+1, h=n-1, sum = 0;
            while(l<h){
                sum = nums[i]+nums[l]+nums[h];
                int z = Math.abs(target-sum);
                int y = Math.abs(k-target);
                if(z<y) k = sum;
                if(sum < target) l++;
                else{
                    h--;
                }
            }
        }
        return k;
    }
}