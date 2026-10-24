/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode ptr1 = head;
        ListNode ptr2 = head;
        boolean checker = false;
        while(ptr1 != null) {
            if(checker && ptr1 == ptr2) {
                return true;
            }
            ptr1 = ptr1.next;
            if(checker) ptr2 = ptr2.next;
            checker = !checker;
        }
        return false;
    }
}
