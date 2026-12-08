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
    public ListNode oddEvenList(ListNode head) {
        if(head == null){
            return null;
        }

        ListNode temp = new ListNode(head.val);
        ListNode temp1, temp2;
        temp1=head;
        temp2=temp;
        int n=1;
        while(head.next!=null){
            head=head.next;
            n++;
            if(n%2!=0){
                temp.next = new ListNode();
                temp=temp.next;
                temp.val=head.val;
            }

        }
        head=temp1;
        n=1;
        while(head.next!=null){
            head=head.next;
            n++;
            if(n%2==0){
                temp.next = new ListNode();
                temp=temp.next;
                temp.val=head.val;
            }
        }
        temp=temp2;
   return temp;
    }
}
