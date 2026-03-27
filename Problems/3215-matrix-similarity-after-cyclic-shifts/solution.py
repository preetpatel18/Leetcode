class Solution:
    def areSimilar(self, mat: List[List[int]], k: int) -> bool:
        r=len(mat)
        c=len(mat[0])
        for i in range(r):
            for j in range(c):
                if(i%2==0 and mat[i][j] != mat[i][(j+k)%c]): return False
                if(i%2!=0 and mat[i][j] != mat[i][(j-k)%c]): return False
        return True
