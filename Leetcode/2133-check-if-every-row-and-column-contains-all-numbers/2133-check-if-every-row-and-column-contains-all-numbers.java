class Solution {
    public boolean checkValid(int[][] matrix) {

        int row = matrix.length;
        int col = matrix[0].length;

        int n = row;
        
        Map<Integer,Set<Integer>> rows = new HashMap<>();
        Map<Integer,Set<Integer>> cols = new HashMap<>();

        for(int count=0; count<n; count++){
            rows.put(count, new HashSet<>());
            cols.put(count, new HashSet<>());
        }

        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                int val = matrix[i][j];
                rows.get(i).add(val);
                cols.get(j).add(val);
            }
        }

        System.out.println(rows);
        System.out.println(cols);

        for(int k=0; k<row; k++){
            if(rows.get(k).size() != n || cols.get(k).size() != n)
               return false;
        }
        return true;
    }
}