import java.util.*;

class Solution {

    public List<String> addOperators(String num, int target) {

        List<String> ans = new ArrayList<>();

        solve(num, target, 0, 0, 0, "", ans);

        return ans;
    }

    private void solve(
        String num,
        int target,
        int index,
        long currentValue,
        long lastOperand,
        String path,
        List<String> ans
    ) {

        if (index == num.length()) {
            if (currentValue == target) {
                ans.add(path);
            }
            return;
        }

        for (int j = index; j < num.length(); j++) {

            if (j > index && num.charAt(index) == '0') {
                break;
            }

            String part = num.substring(index, j + 1);
            long number = Long.parseLong(part);

            if (index == 0) {

                solve(num, target, j + 1,
                      number, number, part, ans);

            } else {

                solve(num, target, j + 1,
                      currentValue + number,
                      number,
                      path + "+" + part, ans);

                solve(num, target, j + 1,
                      currentValue - number,
                      -number,
                      path + "-" + part, ans);

                solve(num, target, j + 1,
                      currentValue - lastOperand + lastOperand * number,
                      lastOperand * number,
                      path + "*" + part, ans);
            }
        }
    }
}