class Solution {
    private static final int[] rows = {-1, 1, 0, 0};
    private static final int[] cols = {0, 0, -1, 1};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int og = image[sr][sc];
        if (og == color) {
            return image;
        }
        solve(sr, sc, image, color, og);
        return image;
    }
    private void solve(int r, int c, int[][] arr, int color, int og) {
        arr[r][c] = color;
        int n = arr.length;
        int m = arr[0].length;
        for (int i = 0; i < 4; i++) {
            int ni = r + rows[i];
            int nj = c + cols[i];
            if (ni >= 0 && ni < n && nj >= 0 && nj < m && arr[ni][nj] == og) {
                solve(ni, nj, arr, color, og);
            }
        }
    }
}