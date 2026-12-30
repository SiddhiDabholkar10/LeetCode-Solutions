class Solution {
    int initialColor;
    int newColor;
    int rowLen;
    int colLen;
    
    public void dfs(int[][] result, int r, int c){
        if(result[r][c] == initialColor) {
            result[r][c] = newColor;
            if(r>=1) dfs(result, r-1,c);
            if(r+1< rowLen) dfs(result,r+1,c);
            if(c>=1) dfs(result,r,c-1);
            if(c+1 < colLen) dfs(result,r,c+1);
        }

    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        initialColor = image[sr][sc];
        newColor = color;
        if(initialColor == color) return image;
        rowLen = image.length;
        colLen = image[0].length;
        int[][] result = Arrays.stream(image).map(int[]::clone).toArray(int[][]::new);
        dfs(result, sr, sc);
        return result;

    }
}