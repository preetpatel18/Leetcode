class Solution:

    def minimumDistance(self, word: str) -> int:
        T = {}
        terms = 65
        for i in range(5):
            for j in range(6):
                T[chr(terms)] = [i, j]
                terms+=1    
        memoization = {}
        
        def solve(f1, f2, i) -> int:
            if (f1, f2, i) in memoization:
                return memoization[(f1, f2, i)]
            if(i >= len(word)-1): # Last Index
                return 0
            next_char = word[i + 1]

            dist1 = abs(T[f1][0] - T[next_char][0]) + abs(T[f1][1] - T[next_char][1]) # Move Finger1
            if f2 == 0: # move Finger2
                dist2 = 0
            else:
                dist2 = abs(T[f2][0] - T[next_char][0]) + abs(T[f2][1] - T[next_char][1])

            leftSolve = dist1 + solve(next_char, f2, i + 1)
            rightSolve = dist2 + solve(f1, next_char, i + 1)
            
            res = min(leftSolve, rightSolve)
            memoization[(f1, f2, i)] = res
            return res

        return solve(word[0], 0, 0)
