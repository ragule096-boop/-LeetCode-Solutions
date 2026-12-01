class RecentCounter {

    private Queue<Integer> queue;
    private int size;

    public RecentCounter() {
        
        queue = new LinkedList<>();
        size = 0;
    }
    
    public int ping(int t) {
        
        queue.offer(t);
        size++;
        while(queue.size() > 0 && queue.peek() < t - 3000){
            queue.poll();
            size--;
        }
        return size;
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */