class Solution {
    public int numTilings(int n) {
        int mod = 1000000007;
        int dp[] = new int[n+1];
        for(int i=0; i<=n; i++){
            if(i<2){
                dp[i] = 1;
            }else if(i==2){
                dp[i] = 2;
            }else{
                dp[i] = ((2*dp[i-1])%mod + dp[i-3])%mod;
            }
        }
        return dp[n];
    }
}