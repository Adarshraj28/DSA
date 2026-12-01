class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;
        int oldColor = image[sr][sc];
        if(oldColor == color){
            return image;
        }
        int[][] d = {{0 , 1} , {1 , 0} , {0 , -1}, {-1 ,0}};
        Queue <int[]> Q = new LinkedList<>();
        Q.offer(new int[]{sr ,sc});
        image[sr][sc] = color;
        while(!Q.isEmpty()){
            int [] curr = Q.poll();
            int x = curr[0];
            int y = curr[1];
            for(int k = 0 ; k < 4 ; k++){
                int nx = x + d[k][0];
                int ny = y + d[k][1];
                if(nx >= 0 && nx < m && ny >= 0 && ny < n && image[nx][ny]== oldColor){
                    image[nx][ny] = color;
                    Q.offer(new int[]{nx , ny});
                }
            } 
        }
        return image;
       }
       }