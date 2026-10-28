class Solution {
    public int[] dailyTemperatures(int[] t) {
        int[] res = new int[t.length];
        Stack<Integer> stk = new Stack<>();
        for (int i = t.length - 1; i >= 0; i--) {
            while (!stk.isEmpty() && t[i] >= t[stk.peek()]) {
                stk.pop();
            }
            if (stk.isEmpty()) {
                res[i] = 0;
            } else {
                res[i] = stk.peek() - i;
            }
            stk.push(i);
        }
        return res;
    }
}
