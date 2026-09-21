class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        for(int i = 0 ; i < n; i++){
            for(int j = 0 ; j < m; j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }else if(grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        int[][] dir = {{-1,0}, {1,0}, {0, -1},{0, 1}};
        int count = 0;
        boolean[][] vis = new boolean[n][m];
        while(!q.isEmpty() && fresh > 0){
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] curr = q.poll();
                int X = curr[0];
                int Y = curr[1];
                
                for(int[] coord: dir){
                    int child_x = X + coord[0];
                    int child_y = Y + coord[1];

                    if(child_x < 0 || child_x >= n || child_y < 0 || child_y >= m) continue;
                    if(vis[child_x][child_y]) continue;
                    vis[child_x][child_y] = true;
                    if(grid[child_x][child_y] == 1) {
                        grid[child_x][child_y] = 2;
                        q.add(new int[]{child_x, child_y});
                        fresh--;
                    }
                }
            }
            count++;
        }
        return (fresh == 0 ) ? count : -1 ;
    }
}
