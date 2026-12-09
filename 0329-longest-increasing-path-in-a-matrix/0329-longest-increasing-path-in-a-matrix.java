class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        
        int n = matrix.length;
        int m = matrix[0].length;

        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, -1, 0, 1};
        int longestLen = 1;
        int[][] visited = new int[n][m];
        int[][] dp = new int[n][m];

        for(int[] row : dp) {
            Arrays.fill(row, -1);
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                longestLen = Math.max(longestLen, 1 + dfs(visited, matrix, i, j, dRow, dCol, n, m, dp));
            }
        }

        return longestLen;
    }

    private int dfs(int[][] visited, int[][] matrix, int row, int col, int[] dRow, int[] dCol, int n, int m, int[][] dp) {
            
        if(dp[row][col] != -1) return dp[row][col];
            
        int answer = 0;
        for(int i = 0 ; i < 4; i++) {
            int newRow = dRow[i] + row;
            int newCol = dCol[i] + col;
            
            if(newRow < n && newRow >= 0 && newCol < m && newCol >= 0 && visited[newRow][newCol] == 0 && matrix[newRow][newCol] > matrix[row][col]) {
                visited[newRow][newCol] = 1;
                answer = Math.max(answer, 1 + dfs(visited, matrix, newRow, newCol, dRow, dCol, n, m, dp));
                visited[newRow][newCol] = 0;
            }
        }

        return dp[row][col] = answer;
    }
}