class Solution {
    public boolean partitionArray(int[] nums, int k) {
        if(nums.length % k != 0){
            return false;
        }
       
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int groups = nums.length / k;
        
        for (int count : freq.values()) {
            if (count > groups) {
                return false;
            }
        }

        return true;
        
    }
}
