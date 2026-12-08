class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum[] = new long[n];
        sum[0] = nums[0];
        int id = 0;
        long mn = Integer.MAX_VALUE;
        for(int i=1; i<n; i++){
            sum[i] = sum[i-1]+nums[i];
        }
        for(int i=0; i<n; i++){
            long k1 = sum[i]/(i+1);
            long k2 = 0;
            if(i == n-1){
                k2 = 0;
            }else{
                k2 = (sum[n-1]-sum[i])/(n-i-1);
            }
            long z = (long)(Math.abs(k1-k2));
            System.out.println(k1+" "+k2+" "+z);
            if(mn>z){
                id = i;
                mn = z;
            }
        }
        return id;
    }
}