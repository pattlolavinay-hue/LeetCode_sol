class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int tt = 0;
        while(tt<=t){
            if(x<70){
                if(tt+fastRate <= t){
                    x += 1;
                    tt += fastRate;
                }else break;
            }else{
                if(tt+slowRate <= t){
                    x += 1;
                    tt += slowRate;
                }else break;
            }
            System.out.println(tt +" "+ x);
        }
        if(x > 100) return 100;
        return x;
    }
}