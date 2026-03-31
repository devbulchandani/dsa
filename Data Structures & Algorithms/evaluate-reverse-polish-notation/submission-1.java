class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        int i = 0;
        int n = tokens.length;
        while (i < n){
            String s = tokens[i];
            if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")){
                int a = stack.pop();
                int b = stack.pop();
                if (s.equals("+")){
                    stack.push(a + b);
                } else if (s.equals("-") ){
                    stack.push(b - a);
                } else if (s.equals("*")){
                    stack.push(a * b);
                } else {
                    stack.push(b / a);
                }
                System.out.print(stack.peek() + " ");
            } else {
                int num = Integer.parseInt(s);
                stack.push(num);
                System.out.print(stack.peek() + " ");
            }
            i++;
        }
        return stack.pop();
    }
}
