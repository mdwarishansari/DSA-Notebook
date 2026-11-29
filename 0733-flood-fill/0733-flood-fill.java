class Solution {

    // Direction vectors for moving Up, Right, Down, and Left
    private static final int[] DR = {-1, 0, 1, 0};
    private static final int[] DC = {0, 1, 0, -1};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];

        // If the starting pixel already has the target color, no changes are needed
        // (also avoids infinite recursion during DFS)
        if (originalColor == color) {
            return image;
        }

        dfs(image, sr, sc, originalColor, color);
        return image;
    }

    private void dfs(int[][] image, int row, int col, int originalColor, int newColor) {
        int rows = image.length;
        int cols = image[0].length;

        // Stop if out of bounds or if the pixel does not match the original starting color
        if (row < 0 || row >= rows || col < 0 || col >= cols || image[row][col] != originalColor) {
            return;
        }

        // Recolor the current pixel
        image[row][col] = newColor;

        // Explore all 4 orthogonally adjacent pixels
        for (int i = 0; i < 4; i++) {
            int nextRow = row + DR[i];
            int nextCol = col + DC[i];
            dfs(image, nextRow, nextCol, originalColor, newColor);
        }
    }
}