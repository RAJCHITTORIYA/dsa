/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA;
        ListNode b = headB;

        if(headA == null || headB == null) return null;
        while(a != null && b!= null)
        {
            a = a.next;
            b = b.next;
        }

        if(a == null){
            int BextraLen = 0;
            while(b!= null) 
            {
                BextraLen++;
                b = b.next;
            }
            while(BextraLen > 0) {
                headB = headB.next;
                BextraLen--;
            }
        }
        else{
            int AextraLen = 0;
            while(a!= null)
            {
                AextraLen++;
                a = a.next;
            }
            while(AextraLen > 0){
                headA = headA.next;
                AextraLen--;
            }
        }
        while(headA != null && headB != null)
        {
            if(headA == headB) return headA;
            else{
                headA = headA.next;
                headB = headB.next;
            }
        }
        return null;        
    }
}