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
        boolean temp = false;
        while(ptr1 != null) {
            if(temp && ptr1 == ptr2) {
                return true;
            }
            ptr1 = ptr1.next;
            if(temp) ptr2 = ptr2.next;
            temp = !temp;
        }
        return false;
    }
}
