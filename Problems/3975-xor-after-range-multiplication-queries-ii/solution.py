class Solution:
    def xorAfterQueries(self, nums: List[int], queries: List[List[int]]) -> int:
        # n = len(nums)
        MOD = 10**9+7
        # #  queries[i] = [li, ri, ki, vi]
        # for li, ri, ki, vi in queries:
        #     for j in range(li, ri + 1, ki):
        #         nums[j] = (nums[j] * vi) % MOD

        # res = nums[0]
        # for i in range(1, n):
        #     res = res ^ nums[i]
        # return res
        n = len(nums)
        B =  int(n ** 0.5) + 1

        # Final Multiplier for each index
        mul = [1]*n
        small_k = [[] for _ in range(B+1)]

        for li, ri, k, v in queries:
            if k > B:
                for j in range(li, ri+1, k): # Brute Force
                    mul[j] = (mul[j] * v ) % MOD
            else:
                small_k[k].append((li,ri,v))
        
        for k in range(1, B+1):
            if not small_k[k]:
                continue
            
            for r in range(k):
                size = (n-r+k-1)//k
                prefix = [1]* (size+1)

                for li, ri, v in small_k[k]:
                    if li%k!=r:
                        continue
                    L = (li-r)//k
                    R = (ri-r)//k
                    prefix[L] = (prefix[L]*v) % MOD

                    if(R + 1 < len(prefix)):
                        prefix[R+1]=(prefix[R+1] * pow(v,MOD-2,MOD))%MOD
                c=1
                idx=r
                for i in range(size):
                    c=(c*prefix[i])%MOD
                    mul[idx]=(mul[idx]*c)%MOD
                    idx+=k

        res =0
        for i in range(n):
            res^= (nums[i] * mul[i]) % MOD
        return res
