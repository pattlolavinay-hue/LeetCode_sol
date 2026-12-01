class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> lst = new ArrayList<>();
        if(n>=4){
            for(int i=0; i<n-3; i++){
                for(int j=i+1; j<n-2; j++){
                    int k = j+1, l = n-1;
                    while(k<l){
                        long z = (long)nums[i]+nums[j]+nums[k]+nums[l];
                        if(z == target){
                            List<Integer> dup = Arrays.asList(nums[i],nums[j],nums[k],nums[l]);
                            if(!lst.contains(dup)){
                                lst.add(Arrays.asList(nums[i],nums[j],nums[k],nums[l]));
                            }
                            k++;
                        }else if(z<target) k++;
                        else l--;
                    }
                }
            }
        }else{
            return lst;
        }
        return lst;
    }
}