class Solution {

    Map<Character,List<Character>> map = Map.of(
            '2' , List.of('a','b','c'),
            '3' , List.of('d','e','f'),
            '4' , List.of('g','h', 'i'),
            '5' , List.of('j','k','l'),
            '6' , List.of('m','n','o'),
            '7' , List.of('p','q','r','s'),
            '8' , List.of('t','u','v'),
            '9' , List.of('w','x','y','z')
    );

    public List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();
        StringBuilder currentString = new StringBuilder();

        backTrack(0, currentString, result, digits);

        return result;
    }

    public void backTrack(int index, StringBuilder currentString, List<String> result, String digits){

        if(index >= digits.length()){
            result.add(currentString.toString());
            return;
        }

        for(char value : map.get(digits.charAt(index))){
            currentString.append(value);
            backTrack(index+1, currentString, result, digits);
            currentString.deleteCharAt(currentString.length()-1);
        }
    }
}