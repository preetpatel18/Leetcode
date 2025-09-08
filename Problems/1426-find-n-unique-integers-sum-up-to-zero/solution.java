class Solution {
    public int[] sumZero(int n) {
        int[] res = new int[n];
        for(int i = 0; i<(n)/2;i++){
            if(i == n-i) continue;
            res[i] = n-i;
            res[n-i-1]= -(n-i);
        }
        return res;
    }
}
