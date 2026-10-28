class Solution {
    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length-1;
        
        while(r >= l){
            int m = l + (r-l) / 2;
            if(nums[m] > nums[r]) {
                l = m+1;
            }else if(nums[m] < nums[r]) {
                r = m;
            }else{
                return nums[m];
            }
        }
        return nums[r];
    }
}
