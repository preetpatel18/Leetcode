class Solution(object):
    def twoSum(self, nums, target):
        empty_map = {}
        for i, val in enumerate(nums):
            diff = target - val
            if val in empty_map:
                return [empty_map.get(val), i]
            empty_map[diff] = i
        return [0,0]
        
        
