class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for(char ch : s.toCharArray()){
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            }else if(ch == ')' || ch == ']' || ch == '}'){
                if(stack.isEmpty()) return false;
                if(stack.peekFirst() == '(' && ch == ')') stack.pop();
                else if(stack.peekFirst() == '[' && ch == ']') stack.pop();
                else if(stack.peekFirst() == '{' && ch == '}') stack.pop();
                else return false;
            }
        }
        return stack.isEmpty();
    }
}
