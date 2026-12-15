/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
          if(head==null) return null;
        Node temp1=head;
        while(temp1!=null) {
            Node temp=new Node(temp1.val);
            temp.next=temp1.next;
            temp1.next=temp;
            temp1=temp.next;
        }
        temp1=head;
        while(temp1!=null) {
            if(temp1.random!=null)
            temp1.next.random=temp1.random.next;
            temp1=temp1.next.next;
        }
        temp1=head;
        Node ans=head.next;
        Node temp=ans;
        while(temp1!=null) {
            temp1.next=temp1.next.next;
            if(temp.next!=null) {
                temp.next=temp.next.next;
            }
            temp1=temp1.next;
            temp=temp.next;
        }
        return ans;
    }
}
