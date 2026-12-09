class TrieNode{

    public TrieNode[] children;
    public char ch;
    public boolean isWordEnd;

    public TrieNode(char ch){
        this.ch = ch;
        children = new TrieNode[10];
        isWordEnd = false;
    }
}

class Trie{

    private TrieNode root;

    public Trie(){
        root = new TrieNode('\0');
    }

    public void insert(String word){

        TrieNode cur = root;

        for(char character : word.toCharArray()){
            if(cur.children[character - '0'] == null){
                cur.children[character - '0'] = new TrieNode(character);
            }
            cur = cur.children[character - '0'];
        }
        cur.isWordEnd = true;
    }

    public int searchPrefix(String word){

        int count = 0;

        TrieNode cur = root;

        for(char character : word.toCharArray()){
            if(cur.children[character - '0'] == null){
                return count;
            }
            cur = cur.children[character - '0'];
            count++;
        }
        return count;
    }
}

class Solution {
    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        
        Trie trie = new Trie();

        for(int n : arr1){
            trie.insert(String.valueOf(n));
        }

        int longestPrefixCount = 0;

        for(int n : arr2){
            longestPrefixCount = Math.max(longestPrefixCount,trie.searchPrefix(String.valueOf(n)));
        }

        return longestPrefixCount;

    }
}