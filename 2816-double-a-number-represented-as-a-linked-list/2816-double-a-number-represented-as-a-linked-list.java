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
    static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }

        return prev;
    }

    public ListNode doubleIt(ListNode head) {
        head = reverse(head);
        ListNode current = head;
        int carry = 0;

        while(current != null){
            int mult = current.val * 2 + carry;;
            int digit = mult % 10;
            carry = mult/10; 
            current.val = digit;
            if(current.next==null && carry >0 ){
                current.next = new ListNode(carry);
                break;
            }
            
            current = current.next;
       
        }

        head = reverse(head);

        return head;
    }
}