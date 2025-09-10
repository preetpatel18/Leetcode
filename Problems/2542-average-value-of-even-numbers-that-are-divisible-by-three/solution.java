class Solution {
    public int averageValue(int[] nums) {
        int res = 0;
        int total = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i]%6 == 0) {res+=nums[i]; total++;}
        }
        return (total != 0)? res/total:res;
    }
}
