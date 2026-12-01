class Solution {
    public String reverseParentheses(String s) {

        int n = s.length();
        Stack<Integer> stack = new Stack<>();

        int[] pair = new int[n];

        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(ch == '('){
                stack.push(i);
            }
            else if(ch == ')'){
                int open = stack.pop();
                pair[open] = i;
                pair[i] = open;
            }
        }
        
        StringBuilder result = new StringBuilder();
        int direction = 1;
        int i = 0;

        while(i < n){
            char ch = s.charAt(i);
            if(ch == '(' || ch == ')'){
                i = pair[i];
                direction = -direction;
            }
            else{
                result.append(ch);
            }
            i += direction;
        }
        return result.toString();
        
    }

}