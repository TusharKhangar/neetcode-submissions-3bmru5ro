class Solution {
    public boolean isValid(String s) {
        Deque<Character> deque = new ArrayDeque<>();
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == ']' || s.charAt(i) == ')' || s.charAt(i) == '}'){
                if(deque.isEmpty()) return false;
                if(deque.peekFirst() == '[' && s.charAt(i) == ']'){
                    deque.pop();
                }else if(deque.peekFirst() == '{' && s.charAt(i) == '}'){
                    deque.pop();
                }
                else if(deque.peekFirst() == '(' && s.charAt(i) ==')'){
                    deque.pop();
                }else{
                    return false;
                }
            }else{
                deque.push(s.charAt(i));
            }
        }
        return deque.isEmpty();
    }
}
