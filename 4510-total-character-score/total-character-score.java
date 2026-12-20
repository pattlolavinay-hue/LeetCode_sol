class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int tot = 0;
        int[] frq = new int[26];
        for(int i=0; i<word.length(); i++){
            int k = word.charAt(i)-'a';
            frq[k]++;
        }
        for(int i=0; i<chars.length(); i++){
            int k = chars.charAt(i)-'a';
            tot += Math.min(frq[k],limits[i]);
        }
        return tot;
    }
}