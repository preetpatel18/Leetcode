class Solution:
    T = [-1] * (31)
    def fib(self, n: int) -> int:
        if n <= 1:
            return n
        if(n<=1):
            return n
        if(self.T[n] != -1):
            return self.T[n]
        self.T[n] = self.fib(n - 1) + self.fib(n - 2)
        return self.T[n]
