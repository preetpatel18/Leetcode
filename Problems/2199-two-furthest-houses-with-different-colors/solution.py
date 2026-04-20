class Solution:
    def maxDistance(self, color: List[int]) -> int:
        n = len(color)
        res = 0
        for i in range(n):
            if(color[0] != color[i]):
                res = max(res, i)
            if(color[n-1] != color[i]):
                res = max(res, n-i-1)
        return res
