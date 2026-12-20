class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        long mx = Long.MIN_VALUE;
        for(int i=0; i<n; i++){
            mx = Math.max(mx,piles[i]);
        }
        long l=1, hg=mx;
        while(l<=hg){
            int i=0;
            long t = 0, md = l+(hg-l)/2;
            while(i<n){
                t += (piles[i]+md-1)/md;
                i++;
            }
            if(t<=h){
                mx = Math.min(mx,md);
                hg = md-1;
            }else{
                l = md+1;
            }
        }
        return (int)mx;
    }
}