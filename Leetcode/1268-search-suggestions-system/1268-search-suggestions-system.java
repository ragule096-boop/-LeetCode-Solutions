class Pair{

    public boolean isValidPrefix;
    public TrieNode curNode;

    public Pair(boolean isValidPrefix, TrieNode curNode){
        this.isValidPrefix = isValidPrefix;
        this.curNode = curNode;
    }
}

class TrieNode{

    public TrieNode[] children;
    public char ch;
    public boolean isWordEnd;

    public TrieNode(char ch){
        this.ch = ch;
        children = new TrieNode[26];
        isWordEnd = false;
    }

    public Pair searchPrefix(String prefix, StringBuilder product){

        TrieNode cur = this;

        for(char character : prefix.toCharArray()){
            if(cur.children[character - 'a'] == null) {
                return new Pair(false, cur);
            }
            product.append(character);
            cur = cur.children[character - 'a'];
        }
        return new Pair(true, cur);
    }

    public void insertWord(String word){

        TrieNode cur = this;

        for(char character : word.toCharArray()){
            if(cur.children[character - 'a'] == null) {
                cur.children[character - 'a'] = new TrieNode(character);
            }
            cur = cur.children[character - 'a'];
        }
        cur.isWordEnd = true;
    }
}

class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {

        List<List<String>> result = new ArrayList<>();

        TrieNode root = new TrieNode('\0');
        for(String word : products) {
            root.insertWord(word);
        }

        StringBuilder typedWord = new StringBuilder();

        for(int i=0; i<searchWord.length(); i++) {
            typedWord.append(searchWord.charAt(i));
            String stringPrefix = typedWord.toString();
            List<String> prefixProducts = new ArrayList<>();
            StringBuilder product = new StringBuilder();
            Pair pair = root.searchPrefix(stringPrefix, product);
            if(pair.isValidPrefix){
                dfs(pair.curNode, prefixProducts, product);
                result.add(prefixProducts);
            }
            else{
                result.add(prefixProducts);
                for(int j=i+1; j<searchWord.length(); j++){
                    result.add(new ArrayList<>());
                }
                return result;
            }
        }
        return result;
    }

    public void dfs(TrieNode cur, List<String> prefixProducts, StringBuilder product) {

        if(prefixProducts.size() == 3) {
            return;
        }

        if(cur.isWordEnd) {
            prefixProducts.add(product.toString());
        }

        for(int i=0; i<26; i++){
            if(cur.children[i] != null){
                product.append(cur.children[i].ch);
                dfs(cur.children[i], prefixProducts, product);
                product.deleteCharAt(product.length()-1);
            }
            if(prefixProducts.size() == 3) {
                return;
            }
        }
    }
}