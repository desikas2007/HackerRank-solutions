class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n1, n2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        // diff ranges from -999 to +999 (at most 3 consecutive digits), so offset by 1000
        this.memo = new Boolean[n1 + 1][n2 + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        // Base case: both strings fully processed
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: s1[i] is a digit -> try parsing 1, 2, or 3 consecutive digits
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 2: s2[j] is a digit -> try parsing 1, 2, or 3 consecutive digits
        if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // From here on, any remaining s1[i] and s2[j] are guaranteed to be letters
        boolean res = false;
        if (diff > 0) {
            // s1 has extra wildcard characters; match one against s2[j]
            if (j < n2) {
                res = dfs(i, j + 1, diff - 1);
            }
        } else if (diff < 0) {
            // s2 has extra wildcard characters; match one against s1[i]
            if (i < n1) {
                res = dfs(i + 1, j, diff + 1);
            }
        } else {
            // No wildcard offset; characters at s1[i] and s2[j] must match directly
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        }

        return memo[i][j][diff + 1000] = res;
    }
}
