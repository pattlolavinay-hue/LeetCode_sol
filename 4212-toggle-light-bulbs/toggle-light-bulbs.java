class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l = new ArrayList<>();
        int n = bulbs.size();
        int o = 0, f = 1;
        bulbs.sort(null);
        int c[] = new int[101];
        int i = 1, k = 0;
        while(i<101){
            if(k<n && bulbs.get(k)==i){
                c[i] += 1;
                k++;
            }
            else{
                i++;
            }
        }
        for(i =0 ; i<101; i++){
            if(c[i]>=1){
                if(c[i]%2!=0){
                    l.add(i);
                }
                else{
                    l.remove((Integer)i);
                }
            }
        }
        return l;
    }
}