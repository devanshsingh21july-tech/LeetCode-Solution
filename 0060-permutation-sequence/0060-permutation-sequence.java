import java.util.*;

class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> numbers = new ArrayList<>();
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            numbers.add(i);
            if (i < n) fact *= i;
        }

        k--;
        StringBuilder sb = new StringBuilder();

        for (int i = n - 1; i >= 1; i--) {
            int idx = k / fact;
            sb.append(numbers.remove(idx));
            k %= fact;
            fact /= i;
        }
        sb.append(numbers.get(0));

        return sb.toString();
    }
}