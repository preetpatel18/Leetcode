class Solution:
    def judgeCircle(self, moves: str) -> bool:
        i = j=0
        for k in moves:
            if(k == "U"): i+=1
            elif(k =="D"): i-=1
            elif(k == "L"): j+=1
            elif(k == "R"): j-=1
        return i == 0 and j == 0
