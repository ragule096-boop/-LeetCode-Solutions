class DisJointSet{

    public int[] parent;
    public int[] size;

    public DisJointSet(int n){
        parent = new int[n];
        for(int i=0; i<n; i++)
            parent[i] = i;
        size = new int[n];
        Arrays.fill(size, 1);
    }

    public int findParent(int u){

        if(parent[u] == u)
            return u;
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
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        DisJointSet ds = new DisJointSet(n);
        
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            ds.unionBySize(u, v);
        }

        return ds.findParent(source) == ds.findParent(destination);
    }
}