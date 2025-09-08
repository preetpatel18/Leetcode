class Solution {
    public int[] getNoZeroIntegers(int n) {
        for(int i = 1; i < n; i++){
            if ((i+"").contains("0") || (n-i+"").contains("0") ) continue; 
            int A = i;
            int B = n-i;
            if (A + B == n) return new int[] {A, B};
        }
        return new int[2];
    }
}
