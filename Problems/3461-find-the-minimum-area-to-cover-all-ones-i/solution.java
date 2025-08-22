class Solution {
    public int minimumArea(int[][] grid) {
        int top = 0, bottom = grid.length-1, left = 0, right = grid[0].length-1;
        boolean t = false, b = false, l = false, r = false;

        for(int i = 0; i < grid.length; i ++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1 && !t){
                    t = !t;
                    top = i;

                }
                if(grid[grid.length-i-1][grid[0].length-j-1] == 1 && !b){
                    b = !b;
                    bottom = grid.length-i-1;
                }

                if(t && b){
                    break;
                }
            }
        }

        for(int i = 0; i < grid[0].length; i ++){
            for(int j = 0; j < grid.length; j++){
                if(grid[j][i] == 1 && !l){
                    l = !l;
                    left = i;
                }
                if(grid[grid.length-j-1][grid[0].length-i-1] == 1 && !r){
                    r = !r;
                    right = grid[0].length-i-1;
                }
                if(l && r){
                    break;
                }
            }
        }
        
        return (bottom-top+1) * (right - left + 1);
    }
}
