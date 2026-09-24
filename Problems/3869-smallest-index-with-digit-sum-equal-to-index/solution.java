class Solution {
    public int smallestIndex(int[] nums) {
        int min = 101;

        for(int i = 0; i < nums.length; i ++) {
            if(isValid(nums[i], i)){
                min = Math.min(i, min);
            }
        }   
        return (min == 101)? -1: min;
    }
    boolean isValid(int a, int b){
        if(a == 0){
            return a == b;
        }
        int sum = 0;
        while(a > 0){
            sum += a%10;
            a/=10;
        }
        return sum == b;
    }
}
