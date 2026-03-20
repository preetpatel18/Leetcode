class Solution(object):
    def minAbsDiff(self, grid, k):
        """
        :type grid: List[List[int]]
        :type k: int
        :rtype: List[List[int]]
        """
        r = len(grid)
        c = len(grid[0])
        result=[[0 for _ in range(c-k+1)] for _ in range(r-k+1)]
        for i in range(r):
            for j in range(c):
                if(i+k <= r and j+k <= c):
                    temp = [grid[ii][jj] for jj in range(j,j+k) for ii in range(i,i+k)]
                    res = sorted(list(set(temp)))
                    min_diff = min(res[i] - res[i-1] for i in range(1, len(res))) if len(res) > 1 else float('inf')      
                    result[i][j] = 0 if math.isinf(min_diff) else min_diff
        return result
                    
                            
