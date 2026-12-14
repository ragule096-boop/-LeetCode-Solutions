class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int rows = matrix.length;
        int cols = matrix[0].length;
        
        int row = 0;
        int col = cols-1;

        while(row < rows && col >= 0){
            int val = matrix[row][col];
            if(target == val)
                return true;
            else if(target < val)
                col--;
            else
                row++;
        }
        return false;
    }
}