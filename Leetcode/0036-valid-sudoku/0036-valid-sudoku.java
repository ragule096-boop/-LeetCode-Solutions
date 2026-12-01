class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        Set<String> visited = new HashSet<>();

        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j] != '.'){
                    char val = board[i][j];
                    if(!visited.add(val+"at Row"+i) || !visited.add(val+"at col"+j) || !visited.add(val+"at box"+i/3+"-"+j/3))
                       return false;
                }
            }
        }
        return true;
    }
}