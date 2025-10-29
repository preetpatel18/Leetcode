class Solution(object):
    def smallestNumber(self, n):
        """
        :type n: int
        :rtype: int
        """
        num = int(math.log(n,2))+1
        return int(math.pow(2,num))-1
        
