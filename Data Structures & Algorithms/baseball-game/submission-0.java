class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        int res = 0;
        for (int i = 0; i < operations.length; i++){
            if (operations[i].equals("D")){
                stack.push(2 * stack.peek());
                res+=stack.peek();
            } else if (operations[i].equals("C")){
                res-=stack.pop();
            } else if (operations[i].equals("+")){
                int top = stack.pop();
                int newTop = top + stack.peek();
                stack.push(top);
                stack.push(newTop);
                res+=newTop;
            } else {
                stack.push(Integer.parseInt(operations[i]));
                res+=stack.peek();
            }
        }
        return res;
    }
}