class Solution {
    public void backtracking(List<List<Integer>> res, List<Integer> arr, int[] nums, boolean[] b) {

        if(arr.size() == nums.length) {
            res.add(new ArrayList<>(arr));
            return;
        }
        for(int i = 0; i < nums.length; i ++){
            if(b[i]) continue; // visited
            if(i > 0 && nums[i] == nums[i-1] && !b[i-1]) continue;
            arr.add(nums[i]);
            b[i] = true;
            backtracking(res, arr, nums, b);
            arr.remove(arr.size() - 1);
            b[i] = false;
        }
    }

    public List<List<Integer>> permuteUnique(int[] nums) {
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        boolean[] b = new boolean[nums.length];
        if(n == 1) {
            res.add(new ArrayList<>(List.of(nums[0])));
            return res;
        }
        backtracking(res, new ArrayList<>(), nums, b);
        return res;
    }
}
