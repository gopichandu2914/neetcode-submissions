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
       List<Integer> ls = new ArrayList<>();
       ListNode temp=head;
       while(temp!=null)
       {
        ls.add(temp.val);
        temp=temp.next;
       }
       ls.remove(ls.size()-n);
       if(ls.size()==0)
       {
        return null;
       }
       ListNode last = new ListNode(ls.get(0));
       ListNode ans = last;
       for(int i=1;i<ls.size();i++)
       {
        last.next = new ListNode(ls.get(i));
        last =last.next;
        }
        return ans;
    }
}
