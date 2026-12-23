class Solution {
    public long appealSum(String s) {
        int[] a = new int[26];
        int n = s.length();
        Arrays.fill(a,-1);
        int l = n;
        long res = 0;
        for(int i=0; i<n; i++){
            int ch = s.charAt(i)-'a';
            res += (long)(n-i)*(i+(-1)*a[ch]);
            a[ch] = i;
        }
        return res;
    }
}