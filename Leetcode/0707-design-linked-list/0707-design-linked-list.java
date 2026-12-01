class ListNode{

    int val;
    ListNode prev, next;

    public ListNode(int val){
        this.val = val;
        prev = null;
        next = null;
    }
}

class MyLinkedList {

    ListNode head, tail;

    public MyLinkedList(){
        head = new ListNode(-1);
        tail = new ListNode(-1);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int index) {
        
        ListNode cur = head.next;
        while(cur != tail){
            if(index == 0){
                return cur.val;
            }
            index--;
            cur = cur.next;
        }
        return -1;
    }
    
    public void addAtHead(int val) {

        ListNode nextNode = head.next;
        ListNode newNode = new ListNode(val);

        head.next = newNode;
        newNode.next = nextNode;

        newNode.prev = head;
        nextNode.prev = newNode;


    }
    
    public void addAtTail(int val) {
        
        ListNode prevNode = tail.prev;
        ListNode newNode = new ListNode(val);

        prevNode.next = newNode;
        newNode.next = tail;

        newNode.prev = prevNode;
        tail.prev = newNode;

    }
    
    public void addAtIndex(int index, int val) {

        ListNode cur = head.next;
        ListNode prevNode;
        ListNode newNode = new ListNode(val);

        
        while(cur != null){
            if(index == 0){
                prevNode = cur.prev;
                prevNode.next = newNode;
                newNode.next = cur;

                newNode.prev = prevNode;
                cur.prev = newNode;
                return;
            }
            index--;
            cur = cur.next;
        }
        
    }
    
    public void deleteAtIndex(int index) {

        ListNode cur = head.next;

        while(cur != tail){
            if(index == 0){
                ListNode prevNode = cur.prev;
                prevNode.next = cur.next;
                cur.next.prev = prevNode;
                return;
            }
            index--;
            cur = cur.next;
        }
    }
}


/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */