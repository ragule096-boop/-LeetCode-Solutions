class DisJoinSet{

    public int[] parent;
    public int[] size;

    public DisJoinSet(int n){
        parent = new int[n];
        for(int i=0; i<n; i++){
            parent[i] = i;
        }
        size = new int[n];
        Arrays.fill(size, 1);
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
    public int removeStones(int[][] stones) {
        
        int row = 0;
        int col = 0;

        int numberOfStones = 0;

        for(int[] stone : stones) {
            int rowNum = stone[0];
            int colNum = stone[1];
            row = Math.max(row, rowNum);
            col = Math.max(col, colNum);
            numberOfStones++;
        }

        DisJoinSet ds = new DisJoinSet(row + col + 2);

        for(int[] stone : stones){
            int rowNodeValue = stone[0];
            int colNodeValue = stone[1] + row + 1;
            ds.unionBySize(rowNodeValue, colNodeValue);
        }

        int numberOfComponents = 0;

        for(int i=0; i<row+col+1; i++) {
            if(ds.findParent(i) == i && ds.size[i] > 1) {
                numberOfComponents++;
            }
        }

        return numberOfStones - numberOfComponents;
    }
}