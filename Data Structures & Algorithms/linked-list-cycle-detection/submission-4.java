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
    public boolean hasCycle(ListNode head) {
        // if(head==null)
        // {
        //     return false;
        // }
        // Set<ListNode> set = new HashSet<>();
        // while(head.next!=null)
        // {
        //     if(set.contains(head.next))
        //     {
        //         return true;
        //     }
        //     set.add(head.next);
        //     head = head.next;
        // }
        // return false;


        if(head==null)
        {
            return false;
        }
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null)
        {
            slow = slow.next;
            fast =fast.next.next;

            if(slow ==fast)
            {
                return true;
            }
        }
        return false;
    }
}
