class Solution {
    public int numDecodings(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }

        int n = s.length();
        int prev2 = 1; // ways to decode empty prefix
        int prev1 = 1; // ways to decode s[0..0] (valid since s[0] != '0')

        for (int i = 1; i < n; i++) {
            int curr = 0;

            int oneDigit = s.charAt(i) - '0';
            if (oneDigit >= 1 && oneDigit <= 9) {
                curr += prev1;
            }

            int twoDigits = (s.charAt(i - 1) - '0') * 10 + oneDigit;
            if (twoDigits >= 10 && twoDigits <= 26) {
                curr += prev2;
            }

            if (curr == 0) {
                return 0;
            }

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }
}