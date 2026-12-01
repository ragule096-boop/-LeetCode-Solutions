class Solution {

    int result = -1;

    public int longestCycle(int[] edges) {
        
        int[] visited = new int[edges.length];

        for(int i=0; i<edges.length; i++){
            Map<Integer,Integer> distanceMap = new HashMap<>();
            distanceMap.put(i, 1);
            if(visited[i] == 0)
                dfs(i,visited,distanceMap,edges);
        }
        return result;

    }

     public void dfs(int node, int[] visited, Map<Integer,Integer> distanceMap, int[] edges){

            visited[node] = 1;
            int neighbour = edges[node];

            if(neighbour != -1 && visited[neighbour] == 0){
                distanceMap.put(neighbour, distanceMap.get(node) + 1);
                dfs(neighbour, visited, distanceMap, edges);
            }
            else if(neighbour != -1 && distanceMap.containsKey(neighbour))
               result = Math.max(result, distanceMap.get(node) - distanceMap.get(neighbour) + 1);
               
        }
}
