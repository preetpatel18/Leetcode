class Solution {

    public void backtracking(List<List<Integer>> res, List<Integer> arr, int[] nums) {
        
        if(arr.size() == nums.length) {
            res.add(new ArrayList<>(arr));
            return;
        }
        for(int i = 0; i < nums.length; i ++){
            if(arr.contains(nums[i])) continue;
            arr.add(nums[i]);
            backtracking(res, arr, nums);
            arr.remove(arr.size() - 1);
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        if(n == 1) {
            res.add(new ArrayList<>(List.of(nums[0])));
            return res;
        }
        backtracking(res, new ArrayList<>(), nums);
        return res;
    }
}
