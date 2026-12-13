class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int n = spells.length, m = potions.length;
        int[] arr = new int[n];
        Arrays.sort(potions);
        for(int i=0; i<n; i++){
            int l=0, h=m-1;
            while(l<=h){
                int md = l+(h-l)/2;
                long k = (long)spells[i]*potions[md];
                if(k<success){
                    l = md+1;
                }else{
                    h = md-1;
                }
            }
            arr[i] = m-h-1;
        }
        return arr;
    }
}