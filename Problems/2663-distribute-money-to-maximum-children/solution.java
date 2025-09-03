class Solution {
    public int distMoney(int money, int children) {
        if (money < children) return -1;
        money -= children;

        int res = Math.min(money / 7, children);
        money -= res * 7;
        children -= res;

        if (children == 0 && money > 0) {
            res--;
        } else if (children == 1 && money == 3) {
            res--;
        }

        return res;
    }
}
