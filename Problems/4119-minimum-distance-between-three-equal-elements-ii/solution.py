class Solution:
    def minimumDistance(self, nums: List[int]) -> int:
        hist = {}
        n = len(nums)
        for i in range(n):
            if nums[i] not in hist:
                hist[nums[i]] = []
            hist[nums[i]].append(i)
        dist = float('inf')
        for i in hist.values():
            if len(i) >= 3:
                for j in range(len(i) - 2):
                    f, k = i[j], i[j+2]
                    dist = min(dist, 2 * (k - f))
        return dist if (dist != float('inf')) else -1
