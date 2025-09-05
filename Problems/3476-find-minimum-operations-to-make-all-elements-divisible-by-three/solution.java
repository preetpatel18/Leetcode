class Solution {
    public int minimumOperations(int[] nums) {
        int res = 0;
        for(int i = 0; i < nums.length; i++){
            int pt = nums[i];
            if((pt+1)%3 == 0 || (pt-1)%3==0)
                res++;
        }
        return res;
    }
}
