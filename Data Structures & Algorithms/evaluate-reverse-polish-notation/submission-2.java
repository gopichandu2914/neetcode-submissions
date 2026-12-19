class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(String token:tokens)
        {
            if(token.equals("*")|| token.equals("-")|| token.equals("+")||token.equals("/"))
            {
                int a;
                int b;
               switch(token)
               {
                case "*":  
                a = stack.pop();
                b = stack.pop();
                stack.push(b*a);
                break;
                case "/":  
                a = stack.pop();
                b = stack.pop();
                stack.push(b/a);
                break;
                case "+":  
                a = stack.pop();
                b = stack.pop();
                stack.push(b+a);
                break;
                case "-":  
                a = stack.pop();
                b = stack.pop();
                stack.push(b-a);
                break;
              

               }
            }
            else
            {
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.peek();
    }
}
