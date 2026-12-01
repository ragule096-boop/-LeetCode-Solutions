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

    public ListNode reverseList(ListNode node){

        ListNode prev = null;
        ListNode cur = node;

        while(cur != null){
            ListNode temp = cur.next;
            cur.next = prev;
            prev = cur;
            cur = temp;
        }
        return prev;
    }

    public ListNode findKthNode(ListNode cur, int k){

        k--;
        while(cur != null && k > 0){
            cur = cur.next;
            k--;
        }
        return cur;
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        
        ListNode temp = head;
        ListNode lastNode = null, nextNode = null;


        while(temp != null){
            ListNode kthNode = findKthNode(temp, k);
            if(kthNode == null){
                if(lastNode != null)
                    lastNode.next = nextNode;
                break;
            }
            nextNode = kthNode.next;
            kthNode.next = null;
            reverseList(temp);

            if(temp == head)
                head = kthNode;
            else
                lastNode.next = kthNode;
            lastNode = temp;
            temp = nextNode;
        }
        return head;
    }
}