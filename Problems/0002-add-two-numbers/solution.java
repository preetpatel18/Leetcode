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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        return solve(l1,l2,0);
    }
    public ListNode solve(ListNode n1, ListNode n2, int remainder){
        if(n1 == null && n2 == null && remainder  == 0){
            return null;
        }
        int k1 =(n1 != null)? n1.val: 0;
        int k2 =(n2 != null)? n2.val: 0;

        int sum = k1  + k2 + remainder;
        ListNode node = new ListNode(sum%10);
        node.next = solve(
            (n1 == null)? null:  n1.next,
            (n2 == null)? null: n2.next,
            sum/10
        );
        return node;
    }
}
