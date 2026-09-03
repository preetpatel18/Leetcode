class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int difference = target - nums[i];
            int remainder = target - difference;
            if(hm.get(difference) != null){
                return new int[] {hm.get(difference), i};
            }else{
                hm.put(remainder, i);
            }        }
        return null;
    }
}
