class Solution:
    def distance(self, nums: List[int]) -> List[int]:
        n = len(nums)
        freq = {}
        add = {}
        res = [0]*n
        for i in range(n):
            k=nums[i]
            if (k not in freq):
                freq[k] = 1
                add[k] = i
            else:
                res[i] = freq[k]*i - add[k]
                freq[k] += 1
                add[k] += i
        freq={}
        add={}
        for i in range(n-1,-1,-1):
            k=nums[i]
            if (k not in freq):
                freq[k]=1
                add[k] = i
            else:
                res[i] += (add[k] - freq[k]*i)
                freq[k] += 1
                add[k] += i
        return res
