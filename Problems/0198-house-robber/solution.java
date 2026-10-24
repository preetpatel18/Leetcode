class Solution {
    int[] t = new int[101];

    int dp(int[] arr, int index) {
        if (index >= arr.length)
            return 0;
        if (t[index] != -1)
            return t[index];
        int take = arr[index] + dp(arr, index + 2);
        int skip = dp(arr, index + 1);
        t[index] = Math.max(take, skip);
        return t[index];
    }

    public int rob(int[] nums) {
        for (int i = 0; i < 101; i++)
            t[i] = -1;
        int max = dp(nums, 0);
        return max;
    }
}
