class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String element = tokens[i];
            
            if(element.equals("+")){
                int num1 = stack.pop();
                int num2 = stack.pop();
                stack.push(num1+num2);
            }
            else if(element.equals("-")){
                int num1 = stack.pop();
                int num2 = stack.pop();
                stack.push(num2-num1);
            }
            else if(element.equals("*")){
                int num1 = stack.pop();
                int num2 = stack.pop();
                stack.push(num1*num2);
            }
            else if(element.equals("/")){
                int num1 = stack.pop();
                int num2 = stack.pop();
                stack.push(num2/num1);
            }
            else{
                int num = Integer.parseInt(element);
                stack.push(num);
            }
        }
        return stack.pop();
    }
}
