class Solution(object):
    def topKFrequent(self, nums, k):
        s = dict()
        for i in nums:
            if(i not in s): s[i]=1
            else: s[i]+=1
        sorted_s = sorted(s.items(), key=lambda x: x[1], reverse=True)
        return [i for i,f in sorted_s[:k]]
