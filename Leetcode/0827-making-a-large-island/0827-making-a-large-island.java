class DisJointSet{

    public int[] size;
    public int[] parent;

    public DisJointSet(int n){
        size = new int[n];
        Arrays.fill(size, 1);
        parent = new int[n];
        for(int i=0; i<n; i++){
            parent[i] = i;
        }

    }

    public int findParent(int u){

        if(parent[u] == u) return u;
        return parent[u] = findParent(parent[u]);
    }

    public void unionBySize(int u, int v){

        int rootParentOfU = findParent(u);
        int rootParentOfV = findParent(v);

        if(rootParentOfU == rootParentOfV) return;

        if(size[rootParentOfU] < size[rootParentOfV]){
            parent[rootParentOfU] = parent[rootParentOfV];
            size[rootParentOfV] += size[rootParentOfU];
        }
        else if(size[rootParentOfV] < size[rootParentOfU]){
            parent[rootParentOfV] = parent[rootParentOfU];
            size[rootParentOfU] += size[rootParentOfV];
        }
        else{
            parent[rootParentOfV] = parent[rootParentOfU];
            size[rootParentOfU] += size[rootParentOfV];
        }
    }
}
class Solution {
    public int largestIsland(int[][] grid) {

        int[][] directions = {{0,-1}, {0,1}, {-1,0}, {1,0}};

        int largestIsland = 0;

        int n = grid.length, m = grid[0].length;

        DisJointSet ds = new DisJointSet(n * m);

        // step connecting all connected component int multiple set

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 1){
                    for(int[] direction : directions){
                        int neighbourRow = i + direction[0];
                        int neighbourCol = j + direction[1];
                        int currentNodeNum = (i * m) + j;
                        int neighbourNodeNum = (neighbourRow * m) + neighbourCol;
                        if(isValid(neighbourRow, neighbourCol, n, m, grid)){
                            ds.unionBySize(currentNodeNum, neighbourNodeNum);
                        }
                    }
                }
            }
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                Set<Integer> parent = new HashSet<>();
                if(grid[i][j] == 0){
                    for(int[] direction : directions){
                        int neighbourRow = i + direction[0];
                        int neighbourCol = j + direction[1];
                        if(isValid(neighbourRow, neighbourCol, n, m, grid)){
                            int currentNodeNum = (i * m) + j;
                            int neighbourNodeNum = (neighbourRow * m) + neighbourCol;
                            parent.add(ds.findParent(neighbourNodeNum));
                        }
                    }
                    int currentSize = 0;
                    for(int node : parent){
                        currentSize += ds.size[node];
                    }
                    largestIsland = Math.max(largestIsland, currentSize + 1);
                }
            }
        }

        return largestIsland > 0 ? largestIsland : n * m;



        // making large island


    }

    public boolean isValid(int row, int col, int rows, int cols, int[][] grid){

        return row >= 0 && row < rows && col >= 0 && col < cols && grid[row][col] == 1;
    }
}