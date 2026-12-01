class Solution {

    public boolean dfs(char[][] board, int row, int col, int rows, int cols, String word, int index){

        if(index >= word.length())
           return true;

        if(row < 0 || col < 0 || row >= rows || col >= cols || board[row][col] == '#'){
            return false;
        }

        if(board[row][col] != word.charAt(index))
           return false;

        char temp = board[row][col];
        board[row][col] = '#';

        boolean result = (dfs(board, row, col - 1, rows, cols, word, index + 1) ||
                         dfs(board, row, col + 1, rows, cols, word, index + 1) ||
                         dfs(board, row - 1, col, rows, cols, word, index + 1) ||
                         dfs(board, row + 1, col, rows, cols, word, index + 1));

        board[row][col] = temp;

        return result;

    }

    public boolean exist(char[][] board, String word) {
        
        int rows = board.length, cols = board[0].length;

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(board[i][j] == word.charAt(0)){
                    if(dfs(board, i, j, rows, cols, word, 0) == true){
                        return true;
                    }
                }
            }
        }
        return false;
    }
}