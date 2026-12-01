class Solution {
    public int numIslands(char[][] grid) {
        
        int isLandCount = 0;
        int rows = grid.length, cols = grid[0].length;

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(grid[i][j] == '1'){
                    dfs(i, j, grid, rows, cols);
                    isLandCount++;
                }
            }
        }
        return isLandCount;
    }

    public void dfs(int row, int col, char[][] grid, int rows, int cols){

        if(row < 0 || col < 0 || row >= rows || col >= cols || grid[row][col] == '0') return;

        grid[row][col] = '0';

        dfs(row, col-1, grid, rows, cols);
        dfs(row, col+1, grid, rows, cols);
        dfs(row-1, col, grid, rows, cols);
        dfs(row+1, col, grid, rows, cols);
    }
}