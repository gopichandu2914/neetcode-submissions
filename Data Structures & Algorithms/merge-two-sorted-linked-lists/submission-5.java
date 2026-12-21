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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1==null && list2==null)
        {
            return null;
        }
        List<Integer> ls = new ArrayList<>();
        while(list1!=null)
        {
            ls.add(list1.val);
            list1=list1.next;
        }
     
         while(list2!=null)
        {
            ls.add(list2.val);
             list2=list2.next;
        }
        
        Collections.sort(ls);
        ListNode ans1 = new ListNode();
        ListNode ans = new ListNode(ls.get(ls.size()-1),null);
        if(ls.size()==1)
        {
            return ans;
        }
        for(int i=ls.size()-2;i>=0;i--)
        {
            ans1= new ListNode(ls.get(i),ans);
            ans =ans1;
        }
         
        return ans1;
    }
}