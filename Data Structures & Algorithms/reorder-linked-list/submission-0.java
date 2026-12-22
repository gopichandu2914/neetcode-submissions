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
        ListNode slow =head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null)
        {
            slow =slow.next;
            fast=fast.next.next;
        }
        ListNode temp = slow;
        List<Integer> ls = new ArrayList<>();
        while(temp!=null)
        {
            ls.add(temp.val);
            temp=temp.next;
        }
        ListNode ans = new ListNode(ls.get(ls.size()-1));
        ListNode last =ans;
        for(int i=ls.size()-2;i>=0;i--)
        {
            last.next = new ListNode(ls.get(i));
            last =last.next;
        }
        slow.next=null;
        ListNode temp1=head;
        ListNode temp2 =ans;

        while(head.next!=slow.next && ans.next!=null)
        {
            temp1=head.next;
            temp2 =ans.next;
            head.next = ans;
            ans.next = temp1;
            ans = temp2;
            head =temp1;
    
        }
        

    }
}
