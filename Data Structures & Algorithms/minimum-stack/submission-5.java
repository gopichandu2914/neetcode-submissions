class MinStack {
    int min;
    Stack<Integer> stack;
    Stack<Integer> stack1;
    public MinStack() {
        stack = new Stack<>();
        stack1= new Stack<>();
        min = Integer.MAX_VALUE;
    }
    
    public void push(int val) {
        min = Math.min(val,min);
        stack1.push(min);
        stack.push(val);
    }    
    public void pop() {
       stack.pop();
       stack1.pop();
       if(stack.isEmpty() && stack1.isEmpty())
       {
         min=Integer.MAX_VALUE;
       }
       else
       {
        min = stack1.peek();
       }
    }

    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return stack1.peek();
    }
}
