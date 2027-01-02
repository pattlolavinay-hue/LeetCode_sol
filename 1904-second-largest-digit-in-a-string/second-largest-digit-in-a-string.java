class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int a[] = new int[11];
        for(int i=0; i<n; i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                a[s.charAt(i)-'0']++;
            }
        }
        int k=2;
        for(int i=10; i>=0; i--){
            if(a[i]>=1) k--;
            if(k==0) return i;
        }
        return -1;
    }
}