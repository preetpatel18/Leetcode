class Solution {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        double max = Math.sqrt(dimensions[0][0]*dimensions[0][0] + dimensions[0][1]*dimensions[0][1]);
        int res = dimensions[0][0]*dimensions[0][1];

        for(int i=1; i<dimensions.length; i++){
            if(Math.sqrt(dimensions[i][0]*dimensions[i][0] + dimensions[i][1]*dimensions[i][1]) > max){
                max = Math.sqrt(dimensions[i][0]*dimensions[i][0] + dimensions[i][1]*dimensions[i][1]);
                res = dimensions[i][0]*dimensions[i][1];
            }else if (Math.sqrt(dimensions[i][0]*dimensions[i][0] + dimensions[i][1]*dimensions[i][1]) == max){
                if(dimensions[i][0]*dimensions[i][1] > res){
                    max = Math.sqrt(dimensions[i][0]*dimensions[i][0] + dimensions[i][1]*dimensions[i][1]);
                    res = dimensions[i][0]*dimensions[i][1];
                }
            }
        }
        return res;
    }
}
