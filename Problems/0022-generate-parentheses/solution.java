class Solution {
    List<String> res;
    public List<String> generateParenthesis(int n) {
        res = new ArrayList<String>();
        if(n == 1){
            res.add("()");
            return res;
        }
        recur(0,0,"", n);
        return res;
    }

    public void recur (int open, int close, String s, int n){
        if(s.length() == n*2){
            res.add(s);
            return;
        }
        if(open < n) {
            s = push(s, "(");       
            recur(open+1, close, s, n);
            s = pop(s);
        }
        if(close < open){
            s = push(s, ")");
            recur(open, close + 1, s, n);
            s = pop(s);
        }
    }

    String push(String s, String k) {
        return s + k;
    }
    String pop(String s){
        if (s.length() > 0) {
            s = s.substring(0, s.length() - 1);
        }
        return s;
    }

}
