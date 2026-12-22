class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(hm.containsKey(ch)){
                hm.put(ch,hm.get(ch)+1);
            }else{
                hm.put(ch,1);
            }
        }
        if(hm.size()<=k) return 0;
        int z=0;
        while(hm.size()>k){
            int mn = Integer.MAX_VALUE;
            char val = ' ';
            for(char key : hm.keySet()){
                if(hm.get(key)<mn){
                    mn = hm.get(key);
                    val = key;
                }
            }
            z = z+hm.get(val);
            hm.remove(val);
        }
        return z;
    }
}