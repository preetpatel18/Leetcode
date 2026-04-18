# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode]) -> Optional[ListNode]:
        def solve(n1, n2, remainder):
            if not n1 and not n2 and remainder == 0: return None
            v1 = n1.val if n1 else 0
            v2 = n2.val if n2 else 0
            
            s = v1 + v2 + remainder
            node = ListNode(s % 10)
            node.next = solve(
                n1.next if n1 else None,
                n2.next if n2 else None,
                s // 10
            )
            return node
        return solve(l1, l2, 0)
