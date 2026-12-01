class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        Map<Integer,List<int[]>> adjList = new HashMap<>();

        for(int i=1; i<=n; i++){
            adjList.put(i, new ArrayList<>());
        }

        for(int[] time : times){
            int u = time[0];
            int v = time[1];
            int edgeTime = time[2];
            adjList.get(u).add(new int[]{v, edgeTime});
        }
        
        int[] timeArray = new int[n + 1];

        for(int i=0; i<=n; i++) timeArray[i] = Integer.MAX_VALUE;
        timeArray[k] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        pq.offer(new int[]{0, k});

        while(!pq.isEmpty()){
            int[] arr = pq.poll();
            int t = arr[0];
            int node = arr[1];

            if(t > timeArray[node]) continue;

            for(int[] neighbour : adjList.get(node)){
                int neighbourNode = neighbour[0];
                int neighbourTime = neighbour[1];

                if(t + neighbourTime < timeArray[neighbourNode]){
                    int timeRequired =  t + neighbourTime;
                    timeArray[neighbourNode] = timeRequired;
                    pq.offer(new int[]{timeRequired, neighbourNode});
                }
            }
        }

        System.out.println(Arrays.toString(timeArray));

        int result = 0;

        for(int i=1; i<=n; i++){
            if(timeArray[i] == Integer.MAX_VALUE)
               return -1;
            result = Math.max(result, timeArray[i]);
        }
        return result;
    }
}