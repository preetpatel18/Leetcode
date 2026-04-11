class Solution:
    def maximumAmount(self, coins: List[List[int]]) -> int:
        n = len(coins)
        m = len(coins[0])
        T = [[[float('-inf')] * 3 for _ in range(m)] for _ in range(n)]
        def solve(i, j, nue): 
            # Last Cell
            if(i == n-1 and j == m-1):
                if(coins[i][j] < 0 and nue > 0):
                    return 0 # Neutralized it
                return coins[i][j]
            
            # OUT of Bounds
            if (i >= n or j >= m):
                return float('-inf')

            if(T[i][j][nue] != float('-inf')):
                return T[i][j][nue]

            # Take
            take = coins[i][j] + max(solve(i+1,j,nue), solve(i,j+1,nue))

            # Robbed
            skipped = float('-inf')
            if(coins[i][j] < 0 and nue > 0):
                skippedRight = solve(i,j+1,nue-1)
                skippedDown = solve(i+1,j,nue-1)
                skipped = max(skippedRight, skippedDown)
            T[i][j][nue] = max(take, skipped)
            return T[i][j][nue]

        return solve(0, 0, 2)
            
            
