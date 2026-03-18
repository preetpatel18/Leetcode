class Solution(object):
    def countSubmatrices(self, grid, k):
        """
        :type grid: List[List[int]]
        :type k: int
        :rtype: int
        """
        res =0
        for i in range(len(grid)):
            for j in range(len(grid[i])):
                if(i>=1 and j>=1):
                    grid[i][j] = grid[i][j-1] + grid[i-1][j] + grid[i][j] - grid[i-1][j-1]
                elif(j >= 1):
                    grid[i][j] += grid[i][j-1]
                elif(i>=1):
                    grid[i][j] += grid[i-1][j]

                if(grid[i][j] <= k):
                    res+=1

        return res
