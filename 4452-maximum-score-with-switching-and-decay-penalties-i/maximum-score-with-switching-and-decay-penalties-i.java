class Solution {
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        int n = events.length;
        long[][] pf = new long[3][n+1];
        for(int i=0; i<n; i++){
            for(int j=0; j<3; j++){
                pf[j][i+1] = pf[j][i] + events[i][j];
            }
        }
        long[][] dp = new long[n][3];
        long[][] a = new long[n][3];
        for(int i=0; i<n; i++){
            if(i>0){
                for(int j=0; j<3; j++){
                    long b = Long.MIN_VALUE / 4;
                    for(int k=0; k<3; k++){
                        if(k != j){
                            b = Math.max(b, dp[i-1][k]-transitionCost[k][j]);
                        }
                    }
                    a[i][j] = b;
                }
            }
            for(int j=0; j<3; j++){
                long b = Long.MIN_VALUE / 4;
                for(int k=0; k<=i; k++){
                    long l = i-k+1;
                    long bp = pf[j][i+1]-pf[j][k];
                    long dly = (long)decay[j]*l*(l-1)/2;
                    long tot = a[k][j] + bp - dly;
                    if(tot > b){
                        b = tot;
                    }
                }
                dp[i][j] = b;
            }
        }
        return Math.max(dp[n-1][0], Math.max(dp[n-1][1],dp[n-1][2]));
    }
}