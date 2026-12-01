class DisJoinSet{

    public int[] parent;
    public int[] size;

    public DisJoinSet(int n){
        parent = new int[n];
        size = new int[n];
        Arrays.fill(size, 1);
        for(int i=0; i<n; i++) {
            parent[i] = i;
        }
    }

    public int findParent(int u){

        if(parent[u] == u) return u;
        return parent[u] = findParent(parent[u]);
    }

    public void unionBySize(int u, int v){

        int pu = findParent(u);
        int pv = findParent(v);

        if(pu == pv) return;

        if(size[pu] < size[pv]){
            parent[pu] = pv;
            size[pv] += size[pu];
        }
        else if(size[pv] < size[pu]){
            parent[pv] = pu;
            size[pu] += size[pv];
        }
        else{
            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }
}
class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        int[][] directions = {{0,-1},{0,1},{1,0},{-1,0}};
        
        int result = 0;

        int rows = grid.length, cols = grid[0].length;

        DisJoinSet ds = new DisJoinSet(rows * cols);

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(grid[i][j] == 1){
                    for(int[] direction : directions){
                        int neighbourRow = i + direction[0];
                        int neighbourCol = j + direction[1];
                        int currentNodeNum =  i * cols + j;
                        int neighbourNodeNum = neighbourRow * cols + neighbourCol;
                        if(neighbourRow >= 0 && neighbourCol >= 0 && neighbourRow < rows && neighbourCol < cols && grid[neighbourRow][neighbourCol] == 1){
                            ds.unionBySize(currentNodeNum, neighbourNodeNum);
                        }
                    }
                }
            }
        }

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(grid[i][j] == 1){
                    int currentNodeNum =  i * cols + j;
                    int parent = ds.findParent(currentNodeNum);
                    result = Math.max(ds.size[parent], result);
                }
            }
        }
        return result;
    }
}