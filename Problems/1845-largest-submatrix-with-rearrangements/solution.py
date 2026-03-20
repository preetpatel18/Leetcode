class Solution(object):
    def largestSubmatrix(self, matrix):
        """
        :type matrix: List[List[int]]
        :rtype: int
        """
        row = len(matrix)
        col = len(matrix[0])

        maxx = 0
        for i in range(1, row):
            for j in range(col):
                if matrix[i][j] == 1:
                    matrix[i][j] += matrix[i-1][j]
        for row in matrix:
            row.sort(reverse=True)
            for i in range (col):
                maxx = max(maxx, row[i]*(i+1))
                
        return maxx
