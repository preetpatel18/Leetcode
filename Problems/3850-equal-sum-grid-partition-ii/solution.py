class Solution:
    def canPartitionGrid(self, grid: List[List[int]]) -> bool:
        if self.check(grid):
            return True
        r=self.rotate(grid)
        return self.check(r)
    
    def check(self, grid):
        r=len(grid)
        c=len(grid[0])
        RS = [sum(row) for row in grid]
        T = sum(RS)
        totSumP1 = 0
        totSumP2 = T
        tCnt = Counter()
        bCnt = Counter()
        for i in grid: bCnt.update(i)
        for k in range(r-1):
            for i in grid[k]:
                tCnt[i] += 1
                bCnt[i] -= 1
                if bCnt[i] == 0: del bCnt[i]
            totSumP1 += RS[k]
            totSumP2 -= RS[k]
            diff = totSumP1 - totSumP2
            diff2 = totSumP2 - totSumP1
            if(diff==0): return True
            if diff > 0 and diff in tCnt and self.vr(grid, 0, k, c, diff):
                return True
            if diff2 > 0 and diff2 in bCnt and self.vr(grid, k+1, r-1, c, diff2):
                return True
        return False

    def vr(self, grid, r1, r2, c, val):
        r = r2 - r1 + 1
        if r>1 and c>1:return True
        if r == 1: return grid[r1][0] == val or grid[r1][c-1] == val
        if c == 1: return grid[r1][0] == val or grid[r2][0] == val
        return False

    def rotate(self, matrix):
        m=len(matrix)
        n=len(matrix[0])
        res = [[0]*m for _ in range(n)]
        for i in range(m):
            for j in range(n):
                res[j][m-i-1] = matrix[i][j]
        return res
