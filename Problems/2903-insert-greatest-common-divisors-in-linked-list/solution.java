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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode temp = head;
        while(head.next!=null){
            int g = gcd(head.val, head.next.val);
            ListNode tmp = new ListNode(g);
            tmp.next = head.next;
            head.next = tmp;
            head = tmp.next; 
        }
        return temp;
    }

     public int gcd(int a, int b) {
        while(b!=0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
