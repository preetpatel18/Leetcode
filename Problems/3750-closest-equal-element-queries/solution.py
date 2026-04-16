class Solution:
    def solveQueries(self, nums: List[int], queries: List[int]) -> List[int]:
        n = len(nums)
        hashmap = {}
        for i, val in enumerate(nums):
            if( val not in hashmap):
                hashmap[val] = []
            hashmap[val].append(i)
        
        res = []

        for q in queries:
            val = nums[q]
            arr = hashmap[val]

            if len(arr) == 1:
                res.append(-1)
                continue

            pos = bisect_left(arr, q)
            left = arr[pos - 1] if pos > 0 else arr[-1]
            right = arr[pos + 1] if pos < len(arr) - 1 else arr[0]
            d1 = min(abs(q - left), n - abs(q - left))
            d2 = min(abs(q - right), n - abs(q - right))
            res.append(min(d1, d2))

        return res            
