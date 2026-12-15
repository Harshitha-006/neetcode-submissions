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
        if(head==null || head.next==null) return null;
        ListNode ptr1=head;
        ListNode ptr2=head;
        while(n!=0 && ptr2!=null) {
            ptr2=ptr2.next;
            n--;
        }
        if(ptr2 == null) return head.next;
        while(ptr2.next!=null) {
            ptr1=ptr1.next;
            ptr2=ptr2.next;
        }
        ptr1.next=ptr1.next.next;
        return head;
    }
}
