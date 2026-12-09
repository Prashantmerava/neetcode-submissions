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
        ListNode dummy=new ListNode(-1);
        ListNode t=dummy;
        ListNode x=list1;
        ListNode y=list2;

        while(x!=null && y!=null)
        {
            if(x.val<y.val)
            {
                t.next=x;
                t=x;
                x=x.next;
            }
            else{
                t.next=y;
                t=y;
                y=y.next;
            }
        }

        if(x!=null)
        {
            t.next=x;
        }
        else{
            t.next=y;
        }

       return dummy.next;
    }
}