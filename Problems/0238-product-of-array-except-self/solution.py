class Solution(object):
    def productExceptSelf(self, nums):
        l = len(nums)
        left = [1]
        for i in range(1,l):left.append(nums[i-1]*left[i-1])
        right = [1 for i in range(l)]
        for i in range(l-2,-1,-1): right[i] = right[i+1]*nums[i+1]
        return [i*j for i,j in zip(left,right)]
