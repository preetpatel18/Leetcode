class Solution {
    public int trap(int[] h) {
        int n = h.length;
        int[] left = new int[n]; // travers left to right
        int[] right = new int[n]; // travers right to left
        int max = 0;
        for(int i = 0; i < n; i ++) {
            max = Math.max(max, h[i]);
            left[i] = max;
        }
        max = 0;
        for(int i = n - 1; i >= 0; i --) {
            max = Math.max(max, h[i]);
            right[i] = max;
        }
        int res = 0;
        for(int i = 0; i < n; i ++) {
            // Formula = (min(left, right) - i) * 1
            int formula = Math.min(left[i], right[i]) - h[i];
            if(formula > 0) {
                res += formula;
            }
        }
        return res;
    }
}
