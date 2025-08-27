class Solution {
    final int[][] DIRS = { {1,1}, {-1,-1}, {1,-1}, {-1,1} };
    final int[] TURN = { 2, 3, 1, 0 };

    public int lenOfVDiagonal(int[][] grid) {
        int max = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (grid[i][j] != 1) continue;

                for (int direction = 0; direction < 4; direction++) {
                    max = Math.max(max, dfs(i, j, direction, 0, false, grid));
                }
            }
        }
        return max;
    }

    // DFS
    public int dfs(int row, int col, int dirIdx, int max, boolean turned, int[][] grid) {
        if (!inBounds(row, col, grid)) return max;
        if (grid[row][col] != seq(max)) return max;

        int dx = DIRS[dirIdx][0], dy = DIRS[dirIdx][1]; // Global Variable Direction
        int best = dfs(row + dx, col + dy, dirIdx, max + 1, turned, grid);

        if (!turned) {
            int ndir = TURN[dirIdx];
            int ndx = DIRS[ndir][0], ndy = DIRS[ndir][1];
            best = Math.max(best, dfs(row + ndx, col + ndy, ndir, max + 1, true, grid));
        }

        return best;
    }

    int seq(int step) {
        if (step == 0) return 1;
        return (step%2 ==1)? 2:0;
    }

    boolean inBounds(int r, int c, int grid[][]) {
        return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length;
    }
}
