class Solution:
    def minimumDistance(self, nums: List[int]) -> int:
        n = len(nums)
        dist = float('inf')
        found = False
        for i in range(n):
            for j in range(i+1, n):
                for k in range(j+1, n):
                    if (nums[i] == nums[j]) and (nums[i] == nums[k]) and (nums[j] == nums[k]):
                        t = (abs(i - j) + abs(j - k) + abs(k - i))
                        if (dist > t):
                            dist = t
                            found = True
        return -1 if not found else dist
