class Solution {
    public String getPermutation(int n, int k) {
        boolean[] used = new boolean[n + 1];
        int[] count = new int[1];
        String[] ans = new String[1];
        dfs(n, k, used, new StringBuilder(), count, ans);
        return ans[0];
    }
    private void dfs(int n, int k, boolean[] used, StringBuilder temp, int[] count, String[] ans) {
        if (ans[0] != null) return;

        if (temp.length() == n) {
            count[0]++;
            if (count[0] == k) {
                ans[0] = temp.toString();
            }
            return;
        }
        for (int i = 1; i <= n; i++) {
            if (used[i]) continue;
            used[i] = true;
            temp.append(i);
            dfs(n, k, used, temp, count, ans);
            temp.deleteCharAt(temp.length() - 1);
            used[i] = false;
        }
    }
}