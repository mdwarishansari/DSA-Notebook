class Solution {
    // Directions for moving up, down, left, and right
    private static final int[][] DIRS = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;

        // Scan every cell in the grid
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                // Found an unvisited land cell: start of a new island
                if (grid[r][c] == '1') {
                    islands++;
                    // Mark all connected land cells as visited ('0')
                    dfs(grid, r, c, rows, cols);
                }
            }
        }

        return islands;
    }

    private void dfs(char[][] grid, int r, int c, int rows, int cols) {
        // Stop if out of bounds or on water / already-visited land
        if (r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] != '1') {
            return;
        }

        // Sink the current land cell so it isn't counted or visited again
        grid[r][c] = '0';

        // Explore all 4 orthogonally adjacent cells
        for (int[] dir : DIRS) {
            dfs(grid, r + dir[0], c + dir[1], rows, cols);
        }
    }
}