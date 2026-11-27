class Solution {
public:
    vector<int> mem = vector<int>(10001, -1);
    bool dp(vector<int>& nums, int index) {
        if(nums.size()-1==index ) return true;
        if(nums.size() <= index ) return false;
        if(mem[index]!=-1) return mem[index];
        for(int i = 1; i <= nums[index]; i ++) {
            if(dp(nums, index + i)) return mem[index] = true;
        }
        return mem[index] = false;
    }
    bool canJump(vector<int>& nums) {
        return dp(nums, 0);
    }
};
