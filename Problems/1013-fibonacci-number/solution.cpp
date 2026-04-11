class Solution {
public:
    int fib(int n) {
        if(n <= 1){
            return n;
        }
        int T0 = 0, T1 = 1, TI = 0;
        for(int i = 2; i <= n; i++){
            TI = T0 + T1;
            T0 = T1;
            T1 = TI;
        }
        return TI;
    }
};
