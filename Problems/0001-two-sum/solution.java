class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int difference =target - nums[i];
            int remainder = target - difference;
            if(hm.containsKey((Integer)remainder)){
                return new int[]{hm.get(remainder), i};
            }else{
                hm.put(difference, i);
            }
        }
        return null;
    }
}
