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
    public ListNode deleteMiddle(ListNode head) {
        if(head.next == null){
            head=null;

        }
        else{

        int n = 1;
        ListNode temp = head;

        while(head.next!=null){
            n++;
            head = head.next;
        }

        int m = (n/2);
        head = temp;
        int count = 0;
        ListNode temp1;

        while(head.next!=null){
            count ++;
            temp1 = head;
            head = head.next ;
            if(count == m){
                temp1.next=head.next;
            }

        }
        head = temp;
        } 
   return head; 
   }
}
