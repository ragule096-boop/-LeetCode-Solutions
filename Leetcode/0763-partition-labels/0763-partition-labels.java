class Solution {
    public List<Integer> partitionLabels(String s) {
        
        List<Integer> result = new ArrayList<>();

        Map<Character,Integer> map = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, i);
        }

        int N = s.length();

        int startIndex = 0;
        int endIndex = 0;
        while(endIndex < N - 1){
            endIndex = map.get(s.charAt(startIndex));
            for(int i=startIndex+1; i<endIndex; i++){
                int nextCharLastIndex = map.get(s.charAt(i));
                if(nextCharLastIndex > endIndex){
                    endIndex = nextCharLastIndex;
                }
            }
            result.add(endIndex - startIndex + 1);
            startIndex = endIndex + 1;
        }
        return result;
        
    }
}


