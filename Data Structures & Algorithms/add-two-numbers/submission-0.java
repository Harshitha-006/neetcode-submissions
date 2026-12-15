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
        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;
        ListNode ptr1=l1;
        ListNode ptr2=l2;
        int carry=0;
        while(l1!=null || l2!=null) {
            int sum=0+carry;
            if(l1!=null) {
                sum+=l1.val;
                l1=l1.next;
            }
            if(l2!=null) {
                sum+=l2.val;
                l2=l2.next;
            }
            carry=sum/10;
            sum=sum%10;
            temp.next=new ListNode(sum);
            temp=temp.next;
        }
        if(carry==1) temp.next=new ListNode(carry);
        return dummy.next;
    }
}
