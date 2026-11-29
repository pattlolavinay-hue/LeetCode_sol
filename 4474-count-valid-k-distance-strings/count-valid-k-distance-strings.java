class Solution {
    public int countValidStrings(int n, int k) {
        long res = 1;
        long mod = 1000000007;
        for(int i=0; i<k; i++){
            res = (res*26)%mod;
        }
        for(int i=k; i<n; i++){
            res = (res*25)%mod;
        }
        return (int)res;
    }
}