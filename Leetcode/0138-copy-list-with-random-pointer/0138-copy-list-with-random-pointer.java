/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        if(head == null) return head;
        
        Node cur = head;
        while(cur != null){
            Node copy = new Node(cur.val);
            copy.next = cur.next;
            cur.next = copy;
            cur = cur.next.next;
        }

        cur = head;
        while(cur != null){
            if(cur.random != null)
                cur.next.random = cur.random.next;
            cur = cur.next.next;
        }

        Node newHead = head.next;
        cur = head;
        Node newCur = newHead;

        while(cur != null){
            cur.next = newCur.next;
            cur = cur.next;

            if(cur != null)
                newCur.next = cur.next;
            newCur = newCur.next;
        }

        return newHead;
    }
}