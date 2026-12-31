class Solution {
    public long findPermutationDifference(String s, String t) {
        // HashMap<Character,List<Integer>> hm = new HashMap<>();
        // for(int i=0; i<s.length(); i++){
        //     char ch = s.charAt(i);
        //     if(hm.containsKey(ch)){
        //         hm.get(ch).add(i);
        //     }else{
        //         List<Integer> lst = new ArrayList<>();
        //         lst.add(i);
        //         hm.put(ch,lst);
        //     }
        // }
        // long cst = 0;
        // for(int i=0; i<t.length(); i++){
        //     char ch = t.charAt(i);
        //     if(hm.containsKey(ch)){
        //         List<Integer> lst = hm.get(ch);
        //         cst += Math.abs(lst.get(0)-i);
        //         if(lst.size() == 1){
        //             hm.remove(ch);
        //         }else{
        //             lst.remove(0);
        //             hm.put(ch,lst);
        //         }
        //     }
        // }
        long cst = 0;
        Queue<Integer>[] q = new LinkedList[26];
        for(int i=0; i<26; i++){
            q[i] = new LinkedList<>();
        }
        for(int i=0; i<s.length(); i++){
            int n = s.charAt(i)-'a';
            q[n].offer(i);
        }
        for(int i=0; i<t.length(); i++){
            int n = t.charAt(i)-'a';
            cst += Math.abs(i-q[n].poll());
        }
        return cst;
    }
}