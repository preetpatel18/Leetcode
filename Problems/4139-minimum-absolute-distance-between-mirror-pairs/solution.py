class Solution:
    def minMirrorPairDistance(self, nums: List[int]) -> int:
        inv = [int(str(x)[::-1]) for x in nums]
        memo = {}
        res = float('inf')
        for i in range(len(nums)):
            if nums[i] in memo:
                res = min(res, abs(i - memo[nums[i]]))
            memo[inv[i]] = i
        return res if res != float('inf') else -1
                

