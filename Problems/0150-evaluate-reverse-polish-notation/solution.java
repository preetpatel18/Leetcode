class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stk = new Stack<>();
        for(String t: tokens){
            if(t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/")){
                int a = stk.pop();
                int b = stk.pop();
                switch(t) {
                    case "+": stk.push(a + b); break;
                    case "-": stk.push(b - a); break;
                    case "*": stk.push(a * b); break;
                    case "/": stk.push(b / a); break;
                }
            }else{
                stk.push(Integer.parseInt(t));
            }
        }
        return stk.pop();
    }
}
