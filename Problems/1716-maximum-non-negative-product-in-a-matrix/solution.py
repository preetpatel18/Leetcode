class Solution(object):
    def maxProductPath(self, grid):
        memo={}
        def recur(i, j):
            if i >= len(grid) or j >= len(grid[0]):
                return (float('-inf'), float('inf'))

            if i == len(grid)-1 and j == len(grid[0])-1:
                return (grid[i][j], grid[i][j])
            if (i, j) in memo:
                return memo[(i, j)]
            right_max, right_min = recur(i, j + 1)
            down_max, down_min = recur(i + 1, j)
            v = grid[i][j]

            res = []

            if right_max != float('-inf'):
                res.append(v*right_max)
                res.append(v*right_min)
            if down_max != float('-inf'):
                res.append(v*down_max)
                res.append(v*down_min)

            max_prod = max(res)
            min_prod = min(res)

            memo[(i, j)] = (max_prod, min_prod)
            return memo[(i, j)]


        m = recur(0,0)
        return max(m)%(pow(10,9)+7) if max(m)>=0 else -1
