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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        List<Integer> ls = new ArrayList<>();
        List<Integer> ls1 = new ArrayList<>();
        ListNode list1 = l1;
        ListNode list2 = l2;
        while(list1!=null)
        {
            ls.add(list1.val);
            list1 =list1.next;
        }
        while(list2!=null)
        {
            ls1.add(list2.val);
            list2 =list2.next;
        }

        // int sum =0;
        // int sum1=0;
        // for(int i=ls.size()-1;i>=0;i--)
        // {
        //     sum=sum*10+ls.get(i);
           
        // }
        // for(int i=ls1.size()-1;i>=0;i--)
        // {
        //     sum1=sum1*10+ls1.get(i);
        // }
        // int val = sum+sum1;
        


        List<Integer> result = new ArrayList<>();
        int carry =0;
        int i1=0;
        while(i1<ls.size() || i1<ls1.size())
        {
            if(i1>=ls.size())
            {
            int total = 0+ls1.get(i1)+carry;
            result.add(total%10);
            carry = total/10;
            }
            else if(i1>=ls1.size())
            {
            int total = 0+ls.get(i1)+carry;
            result.add(total%10);
            carry = total/10;
            }
            else
            {
            int total = ls.get(i1)+ls1.get(i1)+carry;
            result.add(total%10);
            carry = total/10;
            }
            i1++;
        }
        if(carry>0)
        {
            result.add(carry);
        }
        ListNode  last = new ListNode(result.get(0));
        
        ListNode ans =last;
       for(int i=1;i<result.size();i++)
        {
            last.next = new ListNode(result.get(i));
            last =last.next;
        }
        return ans;
    }
}