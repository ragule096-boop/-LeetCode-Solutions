class TrieNode {

    public char ch;
    public TrieNode[] children;
    public boolean isWordEnd;
    public int prefixCount;

    public TrieNode(char ch) {
        this.ch = ch;
        children = new TrieNode[26];
        isWordEnd = true;
        prefixCount = 1;
    }
}

class Trie {

    private TrieNode root;

    public Trie() {
        root = new TrieNode('\0');
    }

    public void addWord(String word) {

        TrieNode cur = root;

        for(char character : word.toCharArray()) {
            if(cur.children[character - 'a'] == null) {
                cur.children[character - 'a'] = new TrieNode(character);
            }
            else {
                cur.children[character-'a'].prefixCount++;
            }
            cur = cur.children[character - 'a'];
        }
        cur.isWordEnd = true;
    }

    public int countPrefix(String prefix) {

        TrieNode cur = root;

        for(char character : prefix.toCharArray()) {
            if(cur.children[character - 'a'] == null) {
                return 0;
            }
            cur = cur.children[character - 'a'];
        }
        return cur.prefixCount;
    }

}

class Solution {
    public int prefixCount(String[] words, String pref) {

        Trie trie = new Trie();
        
        for(String word : words) {
            trie.addWord(word);
        }

        return trie.countPrefix(pref);
    }
}