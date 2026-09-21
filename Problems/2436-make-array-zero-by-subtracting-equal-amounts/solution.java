class Solution {
    public int minimumOperations(int[] nums) {
        HashSet<Integer> hm = new HashSet<>();

        for(int num : nums){
            if(num > 0){
                hm.add(num);
            }
        }

        return hm.size();
    }
}
