class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
        Map<Integer,List<Integer>> adjList = new HashMap<>();

        for(int[] prerequisite : prerequisites){
            int a = prerequisite[0];
            int b = prerequisite[1];
            if(!adjList.containsKey(b))
                adjList.put(b, new ArrayList<>());
            adjList.get(b).add(a);
        }

        int[] indegree = new int[numCourses];

        for(int[] prerequisite : prerequisites){
            indegree[prerequisite[0]]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        for(int i=0; i<numCourses; i++){
            if(indegree[i] == 0){
                queue.add(i);
            }
        }

        int visited = 0;

        while(!queue.isEmpty()){
            int node = queue.poll();
            visited++;
            for(int neighbour : adjList.getOrDefault(node, new ArrayList<>())){
                indegree[neighbour]--;
                if(indegree[neighbour] == 0){
                    queue.add(neighbour);
                }
            }
        }
        return numCourses == visited;
    }
}