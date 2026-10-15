class Solution {
public:
    int k[46] = {0};
    int dp(int n){
        if(n < 0) return 0;
        if(n == 0) return 1;
        if(k[n] != 0) return k[n];
        
        int leftNode = dp(n-1);
        int rightNode = dp(n-2);
        k[n] = leftNode + rightNode;
        return leftNode + rightNode;
    }
    int climbStairs(int n) {
        return dp(n);
    }
};
