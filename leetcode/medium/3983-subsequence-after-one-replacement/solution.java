class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }

        int[] left = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == m) {
                left[i] = m;
            } else {
                left[i] = j;
                j++;
            }
        }

        if (left[n - 1] < m) {
            return true;
        }

        int[] right = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j;
                j--;
            }
        }

        for (int k = 0; k < n; k++) {
            int prevEnd = (k == 0) ? -1 : left[k - 1];
            int nextStart = (k == n - 1) ? m : right[k + 1];

            if (prevEnd + 1 < nextStart) {
                return true;
            }
        }

        return false;
    }
}
