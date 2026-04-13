class Solution:
    def threeSum(self, nums: list[int]) -> list[list[int]]:
        nums = sorted(nums)
        n = len(nums)
        res = [] 
        for i, val in enumerate(nums):
            if i > 0 and nums[i] == nums[i-1]:
                continue
            left = i+1
            right = n-1
            while(left < right):
                s = nums[left] + nums[right]
                if(s > -val):
                    right -= 1
                elif(s < -val):
                    left += 1
                else:
                    while(nums[left] == nums[left+1] and left+1 < right): left += 1 
                    while(nums[right] == nums[right-1] and right-1 > left): right -=1
                    res.append([val, nums[left], nums[right]])
                    left += 1
                    right -= 1

        return list(res)
