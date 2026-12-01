class Solution {
    public boolean canMakeSquare(char[][] grid) {
        
        for(int i=1; i<grid.length; i++){
            for(int j=0; j<grid[0].length; j++){
                if(grid[i][j] == 'B'){
                    char left = i > 0 && j > 0 ? grid[i][j - 1] : '\0';
                    char diagnol = i >= 1 && j >= 1 ? grid[i - 1][j - 1] : '\0';
                    char top = grid[i - 1][j];
                    if(left == 'W' && diagnol == 'W' && top == 'W' || left == 'B' && diagnol == 'B' && top == 'B' || 
                       top == 'B' && diagnol == 'B' || top == 'B' && left == 'B' || left == 'B' && diagnol == 'B')
                       return true;
                    
                }
                else{
                    char left = i > 0 && j > 0 ? grid[i][j - 1] : '\0';
                    char diagnol = i >= 1 && j >= 1 ? grid[i - 1][j - 1] : '\0';
                    char top = grid[i - 1][j];
                    if(left == 'B' && diagnol == 'B' && top == 'B' || left == 'W' && diagnol == 'W' && top == 'W' || 
                       top == 'W' && diagnol == 'W' || top == 'W' && left == 'W' || left == 'W' && diagnol == 'W')
                       return true;
                    
                }
            }
        }
        return false;
    }
}