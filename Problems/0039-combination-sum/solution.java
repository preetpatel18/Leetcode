class Solution {
    public void backtrack(
        List<List<Integer>> res, List<Integer> arr, int[] candidates, int target, int start)
    {
        if(target==0){
            res.add(new ArrayList(arr));
            return;
        }
        if(target < 0) return;

        for(int i = start; i < candidates.length; i ++) {
            arr.add(candidates[i]);
            backtrack(res, arr, candidates, target - candidates[i], i);
            arr.remove(arr.size()-1);
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(res, new ArrayList<>(), candidates, target, 0); // res, comb, candidates, target, start
        return res;
    }
}
