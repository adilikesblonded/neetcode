class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        int i=0;
        while(i<s.length()){
            char ch = s.charAt(i);
            if(ch=='(' || ch == '[' || ch == '{'){
                stack.push(ch);
            }
            if(ch==')' || ch==']' || ch=='}'){
                if(!stack.isEmpty()){
                    if(ch == ')'){
                        if(stack.peek()!='(') return false;
                        stack.pop();
                    }
                    else if(ch == ']'){
                        if(stack.peek()!='[') return false;
                        stack.pop();
                    }
                    else if(ch == '}'){
                        if(stack.peek()!='{') return false;
                        stack.pop();
                    }
                }
                else return false;
            }
            i++;
        }
        if(stack.isEmpty()) return true;
        return false;
    }
}
