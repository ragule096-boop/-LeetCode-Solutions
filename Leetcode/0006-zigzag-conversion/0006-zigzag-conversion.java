class Solution {
    public String convert(String s, int numRows) {
        
        if(numRows == 1 || numRows >= s.length()) return s;

        List<Character>[] pattern = new List[numRows];

        for(int i=0; i<numRows; i++){
            pattern[i] = new ArrayList<>();
        }

        int currentIndex = 0;
        int direction = 1;

        for(int i=0; i<s.length(); i++){
            char character = s.charAt(i);
            pattern[currentIndex].add(character);
            if(currentIndex == 0)
                direction = 1;
            if(currentIndex == numRows - 1)
                direction = -1;
            currentIndex += direction;
        }

        StringBuilder result = new StringBuilder();

        for(int i=0; i<numRows; i++){
            for(char character : pattern[i]){
                result.append(character);
            }
        }
        return result.toString();
    }
}