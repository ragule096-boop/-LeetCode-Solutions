class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {

        double[] result = new double[queries.size()];
        
        Map<String, Map<String, Double>> adjList = new HashMap<>();

        int index = 0;
        for(List<String> equation : equations){
            String equation1 = equation.get(0);
            String equation2 = equation.get(1);
            if(!adjList.containsKey(equation1)){
                adjList.put(equation1, new HashMap<>());
            }
            if(!adjList.containsKey(equation2)){
                adjList.put(equation2, new HashMap<>());
            }
            adjList.get(equation1).put(equation2, values[index]);
            adjList.get(equation2).put(equation1, 1.0 / values[index]);
            index++;
        }

        int position = 0;

        for(List<String> querie : queries){
            String source = querie.get(0);
            String destination = querie.get(1);
            result[position++] = dfs(source, destination, 1.0, adjList, new HashSet<>());
        }
        return result;
        
    }

    public double dfs(String node, String destination, double cur, Map<String, Map<String, Double>> adjList, Set<String> visited){

        if(!adjList.containsKey(node) || !adjList.containsKey(destination)) return -1.0;

        if(node.equals(destination)) return 1.0;

        if(adjList.get(node).containsKey(destination)) return cur * adjList.get(node).get(destination);

        visited.add(node);

        Map<String, Double> neighbourMap = adjList.get(node);

        for(String key : neighbourMap.keySet()){
            if(!visited.contains(key)){
                double result = dfs(key, destination, cur * neighbourMap.get(key), adjList, visited);
                if(result != -1.0){
                    return result;
                }
            }
        }
        return -1.0;
    }
}