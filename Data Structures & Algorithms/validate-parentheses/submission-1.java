class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        if(s.charAt(0) == ')' || s.charAt(0) == '}' || s.charAt(0) == ']') return false;
        for(char ch : s.toCharArray()){
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            }else if(ch == ')' || ch == ']' || ch == '}'){
                if(stack.isEmpty() && (ch == ')' || ch == '}' || ch == ']')) return false;
                if(stack.peekFirst() == '(' && ch == ')') stack.pop();
                else if(stack.peekFirst() == '[' && ch == ']') stack.pop();
                else if(stack.peekFirst() == '{' && ch == '}') stack.pop();
                else return false;
            }
        }
        return stack.isEmpty();
    }
}
