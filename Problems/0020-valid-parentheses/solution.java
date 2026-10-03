class Solution {
    public boolean isValid(String s) {
        if(s.length() <= 1){
            return false;
        }
        Stack<Character> stk = new Stack();
        char[] c = s.toCharArray();
        for(int i = 0; i < c.length; i++){
            if ( c[i] == '{'){
                stk.push('}');
            }else if( c[i] == '('){
                stk.push(')');
            }else if( c[i] == '[') {
                stk.push(']');
            }else if (stk.isEmpty() || stk.pop() != c[i]){
                return false;
            }
        }
        return stk.empty();
    }
}
