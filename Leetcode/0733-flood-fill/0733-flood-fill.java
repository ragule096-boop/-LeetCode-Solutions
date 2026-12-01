class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        if(image == null || image.length == 0) return image;

        int[][] directions = {{0,-1},{0,1},{-1,0},{1,0}};

        int n = image.length;
        int m = image[0].length;
        
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{sr, sc});

        int initialColor = image[sr][sc];

        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i=0; i<size; i++){
                int[] node = queue.poll();
                int currentRow = node[0];
                int currentCol = node[1];
                image[currentRow][currentCol] = color;
                for(int[] dir : directions){
                    int neighRow = currentRow + dir[0];
                    int neighCol = currentCol + dir[1];
                    if(neighRow >= 0 && neighCol >= 0 && neighRow < n && neighCol < m && 
                        image[neighRow][neighCol] != color && image[neighRow][neighCol] == initialColor){
                        queue.offer(new int[]{neighRow, neighCol});
                    }
                }
            }
        }
        return image;

    }
}