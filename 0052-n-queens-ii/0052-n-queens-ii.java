class Solution {
    int count = 0;

    public boolean isValid(char[][] mat, int row, int col, int n) {
        for (int i = row - 1; i >= 0; i--) {
            if (mat[i][col] == 'Q') {
                return false;
            }
        }
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (mat[i][j] == 'Q') {
                return false;
            }
        }
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (mat[i][j] == 'Q') {
                return false;
            }
        }
        return true;
    }

    public int totalNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        count = 0;
        char[][] mat = new char[n][n];
        for (int i = 0; i < n; i++) {
            java.util.Arrays.fill(mat[i], '.');
        }
        solve(0, mat, ans, n);
        return count;
    }

    public void solve(int row, char[][] mat, List<List<String>> ans, int n) {
        if (row == n) {
            List<String> board = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                board.add(new String(mat[i]));
            }
            ans.add(board);
            count++;
            return;
        }
        for (int col = 0; col < n; col++) {
            if (isValid(mat, row, col, n)) {
                mat[row][col] = 'Q';
                solve(row + 1, mat, ans, n);
                mat[row][col] = '.';
            }
        }
    }
}