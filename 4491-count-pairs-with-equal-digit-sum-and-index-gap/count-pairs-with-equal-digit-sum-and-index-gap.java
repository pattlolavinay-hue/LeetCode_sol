class Solution {
    public static int digitSum(int num){
        int sum = 0;
        while(num>0){
            sum += num%10;
            num /= 10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        long cnt = 0;
        int n = nums.length;
        int[] fre = new int[82];
        for(int j=d; j<n; j++){
            int i=j-d;
            fre[digitSum(nums[i])]++;
            cnt += fre[digitSum(nums[j])];
        }
        return cnt;
    }
}