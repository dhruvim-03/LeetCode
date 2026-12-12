class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n = A.length;
        int[] freq = new int[n + 1];
        int[] C = new int[n];
        int common = 0;

        for (int i = 0; i < n; i++) {
            int a = A[i];
            freq[a]++;
            if (freq[a] == 2) {
                common++;
            }

            int b = B[i];
            freq[b]++;
            if (freq[b] == 2) {
                common++;
            }

            C[i] = common;
        }

        return C;
    }
}