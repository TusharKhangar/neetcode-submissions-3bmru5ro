class MinStack {
    Deque<Integer> min = new ArrayDeque<>();
    Deque<Integer> normal = new ArrayDeque<>();
    public MinStack() {
        
    }
    
    public void push(int val) {
        normal.push(val);
        if(min.isEmpty()) min.push(val);
        else min.push(Math.min(min.peekFirst(),val));
    }
    
    public void pop() {
        normal.pop();
        min.pop();
    }
    
    public int top() {
        return normal.peekFirst();
    }
    
    public int getMin() {
        return min.peekFirst();
    }
}
