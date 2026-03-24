class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        for i in board:
            hashset = set()
            for j in i:
                if j == ".": continue
                if(j in hashset):
                    return False
                hashset.add(j)

        for i in range(9):
            hashset = set()
            for j in range(9):
                if board[j][i] == ".": continue
                if(board[j][i] in hashset):
                    return False
                hashset.add(board[j][i])
        
        boxes = [set() for _ in range(9)]
        for i in range(9):
            for j in range(9):
                if board[i][j] == ".": continue
                b = (i//3)*3+(j//3)
                if board[i][j] in boxes[b]:
                    return False
                boxes[b].add(board[i][j])
        return True
