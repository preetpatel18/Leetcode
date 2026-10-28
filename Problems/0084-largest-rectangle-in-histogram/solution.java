class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stk = new Stack<>();
        int res = 0;
        int n = heights.length;
        int[] left = new int[n];
        int[] right = new int[n];

        for(int i = 0; i < n; i ++ ) { // left to right: find minimal to your left
            while(!stk.isEmpty() && heights[stk.peek()] >= heights[i]){
                stk.pop();
            }
            left[i] = stk.isEmpty()? -1: stk.peek();
            stk.push(i);
        }
        while(!stk.isEmpty()) stk.pop();

        for(int i = n-1; i >= 0; i -- ) { // right to left: find minimal to your right
            while(!stk.isEmpty() && heights[stk.peek()] >= heights[i]){
                stk.pop();
            }
            right[i] = stk.isEmpty()? n: stk.peek();
            stk.push(i);
        }
        for(int i = 0; i < n; i ++) {
            res = Math.max(res, heights[i] * (right[i] - left[i] - 1)); 
        }

        return res;
        // O(n^2)
        // int res = 0;
        // for(int i = 0; i < heights.length; i ++) {
        //     int minVal = heights[i];
        //     for(int j = i; j < heights.length; j ++) {
        //         minVal = Math.min(heights[j], minVal);
        //         res = Math.max(res, (minVal * (j - i + 1)));
        //     }
        // }
    }
}
