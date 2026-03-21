class Solution(object):
    def groupAnagrams(self, strs):
        """
        :type strs: List[str]
        :rtype: List[List[str]]
        """
        ls = defaultdict(list)
        for i in strs:
            key=''.join(sorted(i))
            ls[key].append(i)
        
        return list(ls.values())
        
