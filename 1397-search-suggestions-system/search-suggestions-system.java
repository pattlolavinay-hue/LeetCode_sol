class Node{
    Node c[];
    List<String> lst;
    Node(){
        c = new Node[26];
        lst = new ArrayList<>();
    }
}
class Solution {
    public static void Insert(Node root, String[] prod){
        Node temp = root;
        for(int i=0; i<prod.length; i++){
            String s = prod[i];
            root = temp;
            for(int j=0; j<s.length(); j++){
                int k = s.charAt(j)-'a';
                if(root.c[k] == null){
                    root.c[k] = new Node();
                }
                if(root.c[k].lst.size()<3){
                    root.c[k].lst.add(s);
                }
                root = root.c[k];
            }
        }
    }
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        Arrays.sort(products);
        Node root = new Node();
        Insert(root,products);
        List<List<String>> res = new ArrayList<>();
        boolean ok = true;
        for(int i=0; i<searchWord.length(); i++){
            int k = searchWord.charAt(i)-'a';
            if(!ok || root.c[k] == null){
                res.add(new ArrayList<>());
                ok = false;
            }else{
                res.add(root.c[k].lst);
                root = root.c[k];
            }
        }
        return res;
    }
}