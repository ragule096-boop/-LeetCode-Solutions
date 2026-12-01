class TrieNode{

    public char ch;
    public TrieNode[] children;
    public boolean isEnd;

    public TrieNode(char ch){
        this.ch = ch;
        this.children = new TrieNode[26];
        this.isEnd = false;
    }
}

class Trie {
    private TrieNode root;
    public Trie() {
       root = new TrieNode('\0');
    }
    
    public void insert(String word) {
        
        TrieNode cur = root;

        for(int i=0; i<word.length(); i++){
            char character = word.charAt(i);
            if(cur.children[character - 'a'] == null)
                cur.children[character - 'a'] = new TrieNode(character);
            cur = cur.children[character - 'a'];
        }
        cur.isEnd = true;

    }
    
    public boolean search(String word) {
        
        TrieNode cur = root;
        for(int i=0; i<word.length(); i++){
            char character = word.charAt(i);
            if(cur.children[character - 'a'] == null)
               return false;
            cur = cur.children[character - 'a'];
        }
        return cur.isEnd;

    }
    
    public boolean startsWith(String prefix) {
        
        TrieNode cur = root;

        for(int i=0; i<prefix.length(); i++){
            char character = prefix.charAt(i);
            if(cur.children[character - 'a'] == null)
               return false;
            cur = cur.children[character - 'a'];
        }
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