class TrieNode{

    public TrieNode[] children;
    public char ch;
    public boolean isWordEnd;

    public TrieNode(char ch){
        this.ch = ch;
        children = new TrieNode[26];
        isWordEnd = false;
    }
}

class WordDictionary {

    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode('\0');
    }
    
    public void addWord(String word) {
        
        TrieNode cur = root;

        for(char character : word.toCharArray()){
            if(cur.children[character - 'a'] == null){
                cur.children[character - 'a'] = new TrieNode(character);
            }
            cur = cur.children[character - 'a'];
        }
        cur.isWordEnd = true;
    }
    
    public boolean search(String word) {
        
        return dfs(word, root, 0);
    }

    public boolean dfs(String word, TrieNode root, int index){

        if(index == word.length() && !root.isWordEnd) return false;
        if(index == word.length()) return true;
        
        if(word.charAt(index) == '.'){
            for(int i=0; i<26; i++){
                if(root.children[i] != null){
                    if(dfs(word, root.children[i], index+1)){
                        return true;
                    }
                }
            }
            return false;
        }
        else{
            if(root.children[word.charAt(index) - 'a'] == null) return false;
            return dfs(word, root.children[word.charAt(index) - 'a'], index+1);
        }
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */