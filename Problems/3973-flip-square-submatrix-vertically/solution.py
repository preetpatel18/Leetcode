class Solution(object):
    def reverseSubmatrix(self, grid, x, y, k):
        """
        :type grid: List[List[int]]
        :type x: int
        :type y: int
        :type k: int
        :rtype: List[List[int]]
        """
        tk = k
        for i in range(x, x+tk):
            for j in range(y, y+tk):
                temp = grid[i][j]
                grid[i][j]=grid[i+k-1][j]
                grid[i+k-1][j]=temp
            k-=2
            if(k <= 1):break
        return grid
            
