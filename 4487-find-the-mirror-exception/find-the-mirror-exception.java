class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            hs.add(nums[i]);
        }
        for(int i=0; i<nums.length; i++){
            int n = nums[i], res=0;
            while(n>0){
                int t = n%10;
                res = res*10 + t;
                n /= 10;
            }
            if(!hs.contains(res)){
                return nums[i];
            }
        }
        return -1;
    }
}