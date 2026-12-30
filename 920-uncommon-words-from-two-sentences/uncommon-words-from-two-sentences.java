class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        HashMap<String,Integer> hm1 = new HashMap<>();
        int i=0;
        while(i<s1.length()){
            StringBuffer sb = new StringBuffer();
            while(i<s1.length() && s1.charAt(i)!=' '){
                sb.append(Character.toString(s1.charAt(i)));
                i++;
            }
            if(hm1.containsKey(sb.toString())){
                hm1.put(sb.toString(),hm1.get(sb.toString())+1);
            }else{
                hm1.put(sb.toString(),1);
            }
            i++;
        }
        i = 0;
        while(i<s2.length()){
            StringBuffer sb = new StringBuffer();
            while(i<s2.length() && s2.charAt(i)!=' '){
                sb.append(Character.toString(s2.charAt(i)));
                i++;
            }
            if(hm1.containsKey(sb.toString())){
                hm1.put(sb.toString(),hm1.get(sb.toString())+1);
            }else{
                hm1.put(sb.toString(),1);
            }
            i++;
        }
        List<String> lst = new ArrayList<>();
        for(String st : hm1.keySet()){
            if(hm1.get(st) == 1){
                lst.add(st);
            }
        }
        String[] st = new String[lst.size()]; 
        for(i=0; i<lst.size(); i++){
            st[i] = lst.get(i);
        }
        return st;
    }
}