class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        hashset = set(nums)
        ls = sorted(list(hashset))
        m = 0
        res = 0
        if(len(ls)==0):
            return 0

        for i in range(1,len(ls)):
            if ls[i]==ls[i-1]+1:
                m+=1
            else:
                res=max(res, m+1)
                m=0

        res=max(res,m+1)

        return res

