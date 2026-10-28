class Solution {
    public int[] twoSum(int[] n, int target) {
        int left = 0, right = n.length-1;
        while(left <= right){
            int sum = n[left] + n[right];
            if(sum > target){
                right--;
            }else if(sum < target) {
                left++;
            }else{
                break;
            }
        }
        return new int[]{left+1, right+1};
    }
}
