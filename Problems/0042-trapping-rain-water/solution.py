class Solution:
    def trap(self, height: List[int]) -> int:
        n = len(height)
        left = [0] * n
        right = [0] * n
        temp = height[-1]
        temp2 = height[0]
        for i in range(n-2, -1, -1):
            right[i] = temp
            left[n-i-1] = temp2
            if(temp < height[i]):
                temp = height[i]
            if(temp2 < height[n-i-1]):
                temp2 = height[n-i-1]
        res = 0
        for i in range(n):
            total = min(right[i], left[i]) - height[i]
            if (total > 0 ):
                res += total
                
        return res
