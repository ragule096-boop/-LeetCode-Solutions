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
    public ListNode partition(ListNode head, int x) {
        
        ListNode head1 = new ListNode(-1);
        ListNode head2 = new ListNode(-1);

        ListNode l1 = head1;
        ListNode l2 = head2;

        ListNode cur = head;

        while(cur != null){
            if(cur.val < x){
                l1.next = cur;
                l1 = cur;
            }
            else{
                l2.next = cur;
                l2 = cur;
            }
            cur = cur.next;
        }
        l1.next = head2.next;
        l2.next = null;

        return head1.next;
    }
}