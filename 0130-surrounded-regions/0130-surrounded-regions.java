class Solution {
    public void solve(char[][] board) {
        if (board == null || board.length == 0) return;
        
        int rows = board.length;
        int cols = board[0].length;
        
        // Step 1: Start DFS from 'O's on the boundaries (first/last row & column).
        // Any 'O' connected to these is safe from being captured.
        
        // Check first and last columns for every row
        for (int i = 0; i < rows; i++) {
            if (board[i][0] == 'O') {
                dfs(board, i, 0);
            }
            if (board[i][cols - 1] == 'O') {
                dfs(board, i, cols - 1);
            }
        }
        
        // Check first and last rows for every column
        for (int j = 0; j < cols; j++) {
            if (board[0][j] == 'O') {
                dfs(board, 0, j);
            }
            if (board[rows - 1][j] == 'O') {
                dfs(board, rows - 1, j);
            }
        }
        
        // Step 2 & 3: Traverse the board to flip characters
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == 'O') {
                    // This 'O' was not reached by our boundary DFS, so it's surrounded
                    board[i][j] = 'X';
                } else if (board[i][j] == '#') {
                    // This was marked safe by DFS; change it back to 'O'
                    board[i][j] = 'O';
                }
            }
        }
    }
    
    /**
     * Helper method for DFS to mark safe 'O' regions.
     */
    private void dfs(char[][] board, int r, int c) {
        // Base case: if out of bounds or not an 'O', stop
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != 'O') {
            return;
        }
        
        // Mark this safe cell with a temporary character
        board[r][c] = '#';
        
        // Recursively visit all 4 adjacent cells
        dfs(board, r + 1, c); // Down
        dfs(board, r - 1, c); // Up
        dfs(board, r, c + 1); // Right
        dfs(board, r, c - 1); // Left
    }
}