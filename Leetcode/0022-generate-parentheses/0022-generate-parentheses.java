class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> result = new ArrayList<>();

        backTrack(result, 0, 0, n, new StringBuilder());

        return result;
    }

    public void backTrack(List<String> result, int openBracketCount, int closeBracketCount, int n, StringBuilder bracket){

        if(bracket.length() == 2*n) {
            result.add(bracket.toString());
        }

        if(openBracketCount < n) {
            bracket.append("(");
            backTrack(result, openBracketCount+1, closeBracketCount, n, bracket);
            bracket.deleteCharAt(bracket.length()-1);
        }
        if(closeBracketCount < openBracketCount) {
            bracket.append(")");
            backTrack(result, openBracketCount, closeBracketCount+1, n, bracket);
            bracket.deleteCharAt(bracket.length()-1);
        }
    }
}