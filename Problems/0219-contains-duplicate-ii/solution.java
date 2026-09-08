class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, Integer> hs = new HashMap<>(); // Key = nums[i], Value = i
        for(int i = 0 ; i < nums.length; i ++){
            if(hs.get(nums[i]) != null && Math.abs(hs.get(nums[i]) - i) <= k) return true;
            hs.put(nums[i], i);
        }
        return false;
    }
}
