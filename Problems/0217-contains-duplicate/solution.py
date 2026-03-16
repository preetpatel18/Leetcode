class Solution(object):
    def containsDuplicate(self, nums):
        """
        :type nums: List[int]
        :rtype: bool
        """
        hashList = set()

        for i in range(len(nums)):
            if(nums[i] in hashList):
                return True
            hashList.add(nums[i])
        return False
