class Solution {
    public int evalRPN(String[] tokens) {
        
        Stack<Integer> stack = new Stack<>();
        int value1;
        int value2;

        for(String token : tokens){
            if(token.equals("+")){
                value1 = stack.pop();
                value2 = stack.pop();
                stack.push(value1 + value2);
            }
            else if(token.equals("-")){
                value1 = stack.pop();
                value2 = stack.pop();
                stack.push(value2 - value1);
            }
            else if(token.equals("*")){
                value1 = stack.pop();
                value2 = stack.pop();
                stack.push(value1 * value2);
            }
            else if(token.equals("/")){
                value1 = stack.pop();
                value2 = stack.pop();
                stack.push(value2 / value1);
            }
            else{
                value1 = Integer.valueOf(token);
                stack.push(value1);
            }
        }
        return stack.pop();
    }
}