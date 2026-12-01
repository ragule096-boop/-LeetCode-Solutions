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
    public ListNode rotateRight(ListNode head, int k) {
        
        if(k == 0) return head;

        if(head == null || head.next == null) return head;

        int length = 1;

        ListNode tail = head;

        while(tail.next != null){
            length++;
            tail = tail.next;
        }

        k = k % length;

        ListNode cur = head;

        for(int i=0; i<length-k-1; i++)
           cur = cur.next;

        tail.next = head;
        ListNode newHead = cur.next;

        cur.next = null;

        return newHead;
    }
}