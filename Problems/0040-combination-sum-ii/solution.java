class Solution {
    void backtracking(List<List<Integer>> res, List<Integer> arr, int[] nums, int target, int start){
        if(target == 0) {
            if(res.contains(arr)) return;
            res.add(new ArrayList(arr));
            return;
        }else if(target < 0) {
            return;
        }
        for(int i = start; i < nums.length; i++){
            if(i > start && nums[i] == nums[i - 1]) continue;
            arr.add(nums[i]);
            backtracking(res, arr, nums, target - nums[i], i + 1);
            arr.remove(arr.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        backtracking(res, new ArrayList<>(), candidates, target, 0); 
        return res;
    }
}
