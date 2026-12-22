class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return solve(nums, 0, 0, target);
    }
    private int solve(int[] arr, int i, int cs, int target) {
        if (i == arr.length) {
            return cs == target ? 1 : 0;
        }
        int op1 = solve(arr, i + 1, cs + arr[i], target);
        int op2 = solve(arr, i + 1, cs - arr[i], target);
        return op1 + op2;
    }
}