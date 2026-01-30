class Solution(object):
    def reverse(self, x):
        """
        :type x: int
        :rtype: int
        """
        negative = False
        if(x < 0):
            x = abs(x)
            negative = True
        reverse = 0
        while (x > 0) :
            reverse *=10
            reverse += x%10
            x/=10

        if(reverse < -2**31 or reverse > 2**31-1):
            return 0

        if(not negative):
            return reverse
        else:
            return reverse*-1
        

        
