class Solution:
    def minimumDistance(self, nums: List[int]) -> int:
        T = {}
        res = 10**4
        for i in range(len(nums)):
            if nums[i] not in T:
                T[nums[i]] = []
            
            T[nums[i]].append(i)
            if len(T[nums[i]]) >= 3:
                arr = T[nums[i]]
                res = min(res, 2 * (arr[-1] - arr[-3]))

        return res if res != 10**4 else -1
