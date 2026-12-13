class Solution {
    public static boolean isPrime(int x){
        if(x<2) return false;
        for(int i=2; i*i<=x; i++){
            if(x%i == 0)return false;
        }
        return true;
    }
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int c=1;
        for(int i=0; i<n; i++){
            int c1 = 1;
            int a = i;
            for(int j=i+1; j<n; j++){
                int b = j;
                if(isPrime(b-a)){
                    a = b;
                    c1++;
                }
                c = Math.max(c,c1);
            }
        }
        return c;
    }
}