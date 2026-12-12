import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> validStrings(int n) {
        List<String> result = new ArrayList<>();
        backtrack(n, new StringBuilder(), result);
        return result;
    }

    private void backtrack(int n, StringBuilder sb, List<String> result) {
        if (sb.length() == n) {
            result.add(sb.toString());
            return;
        }

        // Always allowed to append '1'
        sb.append('1');
        backtrack(n, sb, result);
        sb.deleteCharAt(sb.length() - 1);

        // Allowed to append '0' only if string is empty or last char is not '0'
        if (sb.length() == 0 || sb.charAt(sb.length() - 1) != '0') {
            sb.append('0');
            backtrack(n, sb, result);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}