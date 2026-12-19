class Node{
    Node c[];
    boolean end;
    Node(){
        c = new Node[26];
        end = false;
    }
}
class Trie {
    Node c[]; 
    Node root, pmt;
    public Trie() {
        c = new Node[26];
        root = new Node();
        pmt = root;
    }

    public void insert(String word) {
        for(int i=0; i<word.length(); i++){
            int k = word.charAt(i)-'a';
            if(root.c[k] == null){
                root.c[k] = new Node();
            }
            root = root.c[k];
        }
        root.end = true;
        root = pmt;
        return;
    }
    
    public boolean search(String word) {
        for(int i=0; i<word.length(); i++){
            int k = word.charAt(i)-'a';
            if(root.c[k] == null){
                root = pmt;
                return false;
            }
            root = root.c[k];
        }
        if(root.end == true) {
            root = pmt;
            return true;
        }
        root = pmt;  
        return false;
    }
    
    public boolean startsWith(String prefix) {
        for(int i=0; i<prefix.length(); i++){
            int k = prefix.charAt(i)-'a';
            if(root.c[k] == null){
                root = pmt;
                return false;
            }
            root = root.c[k];
        }
        root = pmt;
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */