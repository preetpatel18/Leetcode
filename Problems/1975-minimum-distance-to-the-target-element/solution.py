class Solution:
    def getMinDistance(self, nums: List[int], target: int, start: int) -> int:
        n = len(nums)
        res = float('inf')
        left = 0
        right = n-1
        while(left <= right):
            if(nums[left] == target):
                res = min(res, abs(left-start))
            if(nums[right] == target):
                res = min(res, abs(right-start))
            
            left +=1
            right -=1
        
        return res
