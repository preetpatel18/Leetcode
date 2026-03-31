class Solution:
    def isPalindrome(self, s: str) -> bool:
        stack = []
        s=s.lower()
        s1=""
        for i in s:
            if((ord(i) >= 97 and ord(i) <= 122)) or (ord(i) >= 48 and ord(i)<=57):
                stack.append(i)
                s1+=i
        s2=""
        for i in range(len(stack)):
            s2+=stack.pop()
        return s2==s1
