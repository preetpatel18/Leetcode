class Solution:
    def robotSim(self, commands: List[int], obstacles: List[List[int]]) -> int:
        x = y = 0
        # North, East, South, West
        dirs = [(0,1), (1,0), (0,-1), (-1,0)]
        d = 0
        obstacle_set = set(map(tuple, obstacles))
        res = 0
        for i in commands:
            if i == -1:  # turn right
                d = (d + 1) % 4
            elif i == -2:  # turn left
                d = (d - 1) % 4
            else:
                dx, dy = dirs[d]
                for _ in range(i):
                    if (x + dx, y + dy) in obstacle_set:
                        break
                    x += dx
                    y += dy
                    res = max(res, x**2 + y**2)
        return res
