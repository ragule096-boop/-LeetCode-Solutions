class DisJointSet{

    public int[] parent;
    public int[] size;

    public DisJointSet(int n){
        parent = new int[n+1];
        for(int i=0; i<n; i++)
            parent[i] = i;
        size = new int[n+1];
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
    public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;

        DisJointSet ds = new DisJointSet(n);

        int[] result = new int[2];

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            if(ds.findParent(u) == ds.findParent(v)){
                result[0] = u;
                result[1] = v;
                return result;
            }
            ds.unionBySize(u, v);
        }
        return result;
    }
}