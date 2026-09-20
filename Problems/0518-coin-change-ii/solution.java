class Solution {
    int[][] M = new int[5001][301];

    int dp(int amount, int i, int[] coins) {
        if (amount == 0)
            return 1;
        if (amount < 0 || i >= coins.length)
            return 0;
        if (M[amount][i] != -1) {
            return M[amount][i];
        }
        int current = dp(amount - coins[i], i, coins);
        int right = dp(amount, i + 1, coins);
        M[amount][i] = current + right;
        return M[amount][i];
    }

    public int change(int amount, int[] coins) {
        for (int[] i : M) Arrays.fill(i, -1);
        return dp(amount, 0, coins);
    }
}
