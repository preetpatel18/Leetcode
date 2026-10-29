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
    void recur(ListNode cur, ListNode l1, ListNode l2){
        if(l1 == null && l2 != null) {
            cur.next = l2;
            return;
        }else if(l1 != null && l2 == null) {
            cur.next = l1;
            return;
        }else if(l1 == null && l2 == null) {
            return;
        }

        if(l1.val > l2.val){
            cur.next = new ListNode(l2.val);
            recur(cur.next, l1, l2.next);
        }else {
            cur.next = new ListNode(l1.val);
            recur(cur.next, l1.next, l2);
        }
    }
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode res = new ListNode(-1);
        recur(res, list1, list2);
        return res.next;
    }
}
