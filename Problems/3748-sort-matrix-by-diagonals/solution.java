class Solution {
    public int[][] sortMatrix(int[][] grid) {
        for(int i = 0; i < grid.length; i++){
            List<Integer> temp = new ArrayList<>();
            for(int j=0; i + j < grid.length; j++){
                temp.add(grid[i + j][j]);
            }
            temp.sort(Collections.reverseOrder());
            for (int j=0; i + j < grid.length; j++) {
                grid[i + j][j] = temp.get(j);
            }
        }

        for(int i = 1; i < grid.length; i++){
            List<Integer> temp = new ArrayList<>();
            for(int j=0; i + j < grid.length; j++){
                temp.add(grid[j][j + i]);
            }
            Collections.sort(temp);
            for (int j=0; i + j < grid.length; j++) {
                grid[j][j + i] = temp.get(j);
            }
        }
        return grid;
    }
}
