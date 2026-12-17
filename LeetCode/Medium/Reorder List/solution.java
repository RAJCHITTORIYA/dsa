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
    public void reorderList(ListNode head) {

        if(head == null || head.next == null) return;
        // ListNode slow = head;
        // ListNode fast = head;
        // while(fast != null && fast.next != null)
        // {
        //     slow = slow.next;
        //     fast = fast.next.next;
        // }
        // slow is the middle element here
        // step2 : reverse second half
        // ListNode curr = slow;
        // slow.next = null;
        // ListNode prev = null;

        // while(curr != null)
        // {
            
        // }
        

        ListNode first = head;

        while(first != null && first.next != null) {

            ListNode prev = first;
            ListNode last = first.next;

            // Find last node and its previous node
            while(last.next != null) {
                prev = last;
                last = last.next;
            }

            // Remove last node
            prev.next = null;

            // Insert last node after first
            last.next = first.next;
            first.next = last;

            // Move first pointer
            first = last.next;
        }

    }
}