class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
    
        int[] indegree = new int[numCourses];
        Map<Integer,List<Integer>> adjList = new HashMap<>();

        for(int i=0; i<numCourses; i++){
            adjList.put(i, new ArrayList<>());
        }

        for(int[] prerequisite : prerequisites){
            int courseA = prerequisite[0];
            int courseB = prerequisite[1];
            adjList.get(courseB).add(courseA);
            indegree[courseA]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        for(int i=0; i<numCourses; i++){
            if(indegree[i] == 0){
                queue.offer(i);
            }
        }

        int[] result = new int[numCourses];

        int visitedCourse = 0;

        int index = 0;

        while(!queue.isEmpty()){
            int node = queue.poll();
            result[index++] = node;
            visitedCourse++;
            for(int neighbour : adjList.get(node)){
                indegree[neighbour]--;
                if(indegree[neighbour] == 0){
                    queue.offer(neighbour);
                }
            }
        }
        if(visitedCourse == numCourses)
            return result;

        return new int[]{};
    }
}