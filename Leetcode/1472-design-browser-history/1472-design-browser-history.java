class ListNode {

    String page;
    ListNode prev;
    ListNode next;

    public ListNode(String page){
        this.page = page;
        this.prev = null;
        this.next = null;
    }

}

class BrowserHistory {

    ListNode cur;
    public BrowserHistory(String homepage) {

        cur = new ListNode(homepage);
    }
    
    public void visit(String url) {

        ListNode newNode = new ListNode(url);
        newNode.prev = cur;
        cur.next = newNode;
        cur = cur.next;
    }
    
    public String back(int steps) {
        
        while(cur.prev != null && steps > 0){
            cur = cur.prev;
            steps--;
        }
        return cur.page;
    }
    
    public String forward(int steps) {
        
        while(cur.next != null && steps > 0){
            cur = cur.next;
            steps--;
        }
        return cur.page;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */