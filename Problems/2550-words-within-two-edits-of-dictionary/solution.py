class Solution:
    def twoEditWords(self, queries: List[str], dictionary: List[str]) -> List[str]:
        res = []
        dictionary.sort()

        for i in (queries):
            for j in dictionary:
                edits = 0
                for k in range(len(i)):
                    if(i[k] != j[k]):
                        edits+=1
                if(edits <= 2):
                    res.append(i)
                    break
        return res
