class Solution {
    public List<Integer> lexicalOrder(int n) {
        
        List<Integer> result = new ArrayList<>();

        for(int i=1; i<=9; i++){
            dfs(i, result, n);
        }
        return result;
    }

    public void dfs(int currentNum, List<Integer> result, int n){

        if(currentNum > n)
           return;

        result.add(currentNum);
        for(int i=0; i<=9; i++){
            if(currentNum > n) return;
            dfs(currentNum * 10 + i, result, n);
        }
        
    }
}