class DisJointSet{

    public int[] parent;
    public int[] size;

    public DisJointSet(int n){
        parent = new int[n];
        for(int i=0; i<n; i++){
            parent[i] = i;
        }
        size = new int[n];
        Arrays.fill(size, 1);
    }

    public int findParent(int u){

        if(parent[u] == u)
            return u;
        return parent[u] = findParent(parent[u]);
    }

    public void unionBySize(int u, int v){

        int ultimateParentOfU = findParent(u);
        int ultimateParentOfV = findParent(v);

        if(ultimateParentOfU == ultimateParentOfV) return;

        if(size[ultimateParentOfU] < size[ultimateParentOfV]){
            parent[ultimateParentOfU] = ultimateParentOfV;
            size[ultimateParentOfV] += size[ultimateParentOfU];
        }
        else if(size[ultimateParentOfV] < size[ultimateParentOfU]){
            parent[ultimateParentOfV] = ultimateParentOfU;
            size[ultimateParentOfU] += size[ultimateParentOfV];
        }
        else{
            parent[ultimateParentOfV] = ultimateParentOfU;
            size[ultimateParentOfU] += size[ultimateParentOfV];
        }
    }

}
class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        int n = accounts.size();

        DisJointSet ds = new DisJointSet(n);
        
        Map<String,Integer> mailToNode = new HashMap<>();

        for(int i=0; i<n; i++){
            for(int j=1; j<accounts.get(i).size(); j++){
                String email = accounts.get(i).get(j);
                if(!mailToNode.containsKey(email)){
                    mailToNode.put(email, i);
                }
                else{
                    ds.unionBySize(mailToNode.get(email), i);
                }
            }
        }

        List<String>[] mails = new List[n];

        for(int i=0; i<n; i++){
            mails[i] = new ArrayList<>();
        }

        for(String mail : mailToNode.keySet()){
            int node = ds.findParent(mailToNode.get(mail));
            mails[node].add(mail);
        }

        List<List<String>> result = new ArrayList<>();

        for(int i=0; i<n; i++){
            String name = accounts.get(i).get(0);
            if(mails[i].size() >= 1){
                List<String> temp = new ArrayList<>();
                Collections.sort(mails[i]);
                temp.add(name);
                List<String> emails = mails[i];
                for(String email : emails){
                    temp.add(email);
                }
                result.add(temp);
            }
        }
        return result;
    }
}