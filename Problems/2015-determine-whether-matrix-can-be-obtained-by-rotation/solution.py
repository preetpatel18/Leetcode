class Solution(object):
    def findRotation(self, mat, target):
        """
        :type mat: List[List[int]]
        :type target: List[List[int]]
        :rtype: bool
        """
        if(mat==target): return True
        for k in range(3):
            test = [[0]*len(mat) for _ in range(len(mat[0]))]
            for i in range(len(mat)):
                for j in range(len(mat[i])):
                    test[j][i]=mat[i][j]
            for i in range(len(test)):
                left = 0
                right = len(test)-1
                while left < right:
                    test[i][left], test[i][right] = test[i][right], test[i][left]
                    left+=1
                    right-=1
            if(test == target):
                return True
            mat = test
        
        return False
