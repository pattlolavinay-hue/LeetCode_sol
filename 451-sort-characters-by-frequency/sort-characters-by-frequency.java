class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(hm.containsKey(ch)){
                hm.put(ch,hm.get(ch)+1);
            }else{
                hm.put(ch,1);
            }
        }
        StringBuffer sb = new StringBuffer();
        for(int i=0; i<s.length(); i++){
            char ch = ' ';
            int mx = 0;
            for(char key : hm.keySet()){
                if(hm.get(key)>mx){
                    mx = hm.get(key);
                    ch = key;
                }else if(hm.get(key)==mx && key<ch){
                    ch = key;
                }
            }
            hm.remove(ch);
            while(mx>0){
                sb.append(ch);
                mx--;
            }
        }
        return sb.toString();
    }
}