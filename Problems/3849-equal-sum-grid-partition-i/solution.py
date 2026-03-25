class Solution:
    def canPartitionGrid(self, grid: List[List[int]]) -> bool:
        r=len(grid)
        c=len(grid[r-1])
        v=[0 for _ in range(c)]
        for i in range(r):
            for j in range(c):
                v[j]+=grid[i][j]
        
        h=[0 for _ in range(r)]
        for i in range(c):
            for j in range(r):
                h[j]+=grid[j][i]

        tot = sum(v)
        l = 0
        for i in v:
            l+=i
            if l==tot-l: return True

        tot = sum(h)
        t = 0
        for i in h:
            t+=i
            if t==tot-t:return True

        return False                
            
