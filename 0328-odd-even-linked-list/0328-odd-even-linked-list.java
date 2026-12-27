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
        if(head==null ||head.next==null){
            return head;
        }

        ListNode temp = head.next.next;
        int i = 1;

        ListNode oddHead = new ListNode(head.val);
        ListNode oddTail = oddHead;
        ListNode evenHead = new ListNode(head.next.val);
        ListNode evenTail = evenHead;

        while(temp != null){
            if(i%2 != 0){
                ListNode oddTemp = new ListNode(temp.val);
                oddTemp.next = null;
                oddTail.next = oddTemp;
                oddTail = oddTemp;
            }
            else{
                ListNode evenTemp = new ListNode(temp.val);
                evenTemp.next = null;
                evenTail.next = evenTemp;
                evenTail = evenTemp;
            }

            i++;
            temp = temp.next;
        }
        
        oddTail.next = evenHead;

        return oddHead;

    }
}