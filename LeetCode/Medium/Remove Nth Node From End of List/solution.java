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
        ListNode curr = head;
        int size = 0 ;
        while(curr != null)
        {
            curr = curr.next;
            size++;
        }

        if( n == size) return head.next ;
        int prev = size - n - 1;
        curr = head;
        while(prev > 0)
        {
            curr = curr.next;
            prev--;
        }
        curr.next = curr.next.next;
        return head;
        
    }
}