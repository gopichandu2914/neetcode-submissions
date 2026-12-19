class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<tokens.length;i++)
        {
            if(tokens[i].equals("*")|| tokens[i].equals("-")|| tokens[i].equals("+")||tokens[i].equals("/"))
            {
                int a;
                int b;
               switch(tokens[i])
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
                stack.push(Integer.parseInt(tokens[i]));
            }
        }
        return stack.peek();
    }
}
