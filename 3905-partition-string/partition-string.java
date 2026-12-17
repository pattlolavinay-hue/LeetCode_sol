class node{
    node c[];
    node(){
        c = new node[26];
    }
}
class Solution {
    List<String> lst;
    public int Insert(node root, String s, int i){
        StringBuffer sb = new StringBuffer();
        for(i=i; i<s.length(); i++){
            int ch = s.charAt(i)-'a';
            if(root.c[ch] == null){
                root.c[ch] = new node();
                sb.append(s.charAt(i));
                lst.add(sb.toString());
                root = root.c[ch];
                return i;
            }
            sb.append(s.charAt(i));
            root = root.c[ch];
        }
        return i;
    }
    public List<String> partitionString(String s) {
        lst = new ArrayList<>();
        node root = new node();
        int i=0;
        while(i<s.length()){
            i = Insert(root,s,i);
            i++;
        }
        return lst;
    }
}