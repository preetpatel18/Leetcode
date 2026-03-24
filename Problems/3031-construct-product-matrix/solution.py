class Solution:
    def constructProductMatrix(self, grid: List[List[int]]) -> List[List[int]]:
        MOD=12345
        r,c=len(grid),len(grid[0])
        nums=[x for i in grid for x in i]
        l=len(nums)
        s=1

        res = [1]*l
        for i in range(1,l):res[i]=(nums[i-1]*res[i-1])%MOD
        for i in range(l-1,-1,-1): 
            res[i]=(res[i]*s)%MOD
            s=(s*nums[i])%MOD

        ans = [[0]*c for _ in range(r)]
        for i in range(l):
            ans[i//c][i%c] = res[i]
        return ans

