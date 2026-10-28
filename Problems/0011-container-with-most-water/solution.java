class Solution {
    public int maxArea(int[] h) {
        int left = 0;
        int right = h.length-1;
        int max = 0;
        while(left < right){
            int big = Math.min(h[left], h[right]);
            max = Math.max(max, big * (right - left) );
            if(h[left] > h[right]){
                right --;
            }else{
                left ++;
            }
        }
        return max;
    }
}
