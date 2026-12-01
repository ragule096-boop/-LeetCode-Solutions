class Pair{

    String word;
    int count;

    public Pair(String word, int count){
        this.word = word;
        this.count = count;
    }
}

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        
        Set<String> wordSet = new HashSet<>(wordList);
        Queue<Pair> queue = new LinkedList<>();

        queue.offer(new Pair(beginWord, 1));
        wordSet.remove(beginWord);

        while(!queue.isEmpty()){
            Pair pair = queue.poll();
            String currentWord = pair.word;
            int currentCount = pair.count;

            if(currentWord.equals(endWord)) return currentCount;

            char[] wordArray = currentWord.toCharArray();
            for(int i=0; i<wordArray.length; i++){
                char temp = wordArray[i];
                for(char ch='a'; ch<='z'; ch++){
                    wordArray[i] = ch;
                    String transformWord = new String(wordArray);
                    if(wordSet.contains(transformWord)){
                        queue.offer(new Pair(transformWord, currentCount + 1));
                        wordSet.remove(transformWord);
                    }
                }
                wordArray[i] = temp;
            }
        }
        return 0;
    }
}