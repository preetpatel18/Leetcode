class Solution:
    def minimumTotalDistance(self, robot: List[int], factory: List[List[int]]) -> int:
        f = [pos for pos, cap in factory for _ in range(cap)]
        f = sorted(f)
        robot = sorted(robot)
        memo = [[-1] * (len(f) + 1) for _ in range(len(robot) + 1)]
        def solve(i, j):
            if(i >= len(robot)): return 0
            if(j >= len(f)): return float('inf')
            if memo[i][j] != -1:
                return memo[i][j]
            take = abs(robot[i] - f[j]) + solve(i + 1, j + 1)
            skip = solve(i, j + 1)
            memo[i][j] = min(take, skip)
            return memo[i][j]
        return solve(0,0)
