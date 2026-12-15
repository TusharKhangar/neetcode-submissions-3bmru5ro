class Solution {
    public boolean isValid(String s) {
        Deque<Character> deque = new ArrayDeque<>();
        // when i encounter a close bracket i will just match it with the top
        //if it's open i am going to push int
        // i got a bracket as the input, push because it's Open okay we detect this using if statements if it's open then push else do something else take a look at the top of the stack and if they are becoming a pair remove them that's it.
        // but if the brackets are starting from closing then what will we do we are not going to remove from a empty deque and not even checking in it.
        // so what we will do we will just take a if else statements also and check if the stack is empty and we are getting a closing bracket.
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '['){
                deque.push(s.charAt(i));
            }else{
                if(deque.isEmpty()) return false;
                if(deque.peekFirst() == '(' && s.charAt(i) == ')'){
                    deque.removeFirst();
                }
                else if(deque.peekFirst() == '[' && s.charAt(i) == ']'){
                    deque.removeFirst();
                }
                else if(deque.peekFirst() == '{' && s.charAt(i) == '}'){
                    deque.removeFirst();
                }else{
                    return false;
                }
            }
        }
        return (deque.size() > 0)?false:true;
    }
}
