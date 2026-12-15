class MinStack {
    Deque<Integer> stack1 = new ArrayDeque<>();
    Deque<Integer> stack2 = new ArrayDeque<>();
    public MinStack() {
        
    }
    
    public void push(int val) {
        stack1.push(val);
        if(stack2.isEmpty()) stack2.push(val); 
        else stack2.push(Math.min(stack2.peekFirst(),val));
    }
    
    public void pop() {
        stack1.pop();
        stack2.pop();
    }
    
    public int top() {
        return stack1.peekFirst();
    }
    
    public int getMin() {
        return stack2.peekFirst();
    }
}
