class Solution:
    def closestTarget(self, words: List[str], target: str, startIndex: int) -> int:
        temp = 0
        n = len(words)
        i = startIndex
        res = float('inf')
        while (temp < n):
            curIndex = (i+1)% n
            if (words[curIndex] == target):
                goingRight = abs(curIndex - startIndex)
                goingLeft = n - goingRight
                res = min(res, goingRight, goingLeft)
            temp+=1
            i+=1
        return res if res != float('inf') else -1
