/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution {
    public void deleteNode(ListNode node) {
        ListNode temp=node.next;
        ListNode cur=node;

        while(temp.next!=null)
        {
            cur.val=temp.val;
            temp=temp.next;
            cur=cur.next;
        }
        cur.val=temp.val;
        cur.next=null;



        // while(cur.next!=null)
        // {
        //     cur.val=cur.next.val;
        //     cur=cur.next;
        // }
        // cur.next=null;
    }
}