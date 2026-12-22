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
    public ListNode reverseList(ListNode head) {
        // ListNode prev=null;
        // ListNode curr =head;
        // ListNode next =null;
        // while(curr!=null)
        // {
        //     next = curr.next;
        //     curr.next =prev;
        //     prev = curr;
        //     curr =next;
        // }
        // return prev; 



        ListNode temp = head;
        List<Integer> ls = new ArrayList<>();
        while(temp!=null)
        {
            ls.add(temp.val);
            temp=temp.next;
        }
        if (ls.isEmpty()) return null;

        ListNode ans = new ListNode(ls.get(ls.size() - 1));
        ListNode last = ans;

        for (int i = ls.size() - 2; i >= 0; i--) {
            last.next = new ListNode(ls.get(i));
            last = last.next;
        }

        return ans;

    }
}
