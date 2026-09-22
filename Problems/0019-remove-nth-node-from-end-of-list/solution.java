/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int t1 = n;
        ListNode temp = head;
        while(t1 != 0){
            temp = temp.next;
            t1--;
        }
        if(temp == null) return head.next;

        ListNode prev = head;
        while(temp != null && temp.next != null) {
            prev = prev.next;
            temp = temp.next;
        }
        prev.next = prev.next.next;
        return head;
    }
}
