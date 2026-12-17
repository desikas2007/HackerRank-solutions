class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        ans = Math.max(ans, right[n - 2]);

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }

        // Replace first or last element to extend the adjacent run by 1
        ans = Math.max(ans, right[1] + 1);
        ans = Math.max(ans, left[n - 2] + 1);

        // Try replacing each middle element nums[i]
        for (int i = 1; i < n - 1; i++) {
            // Extend only from one side
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            // Bridge nums[i - 1] and nums[i + 1] if they can share an integer difference
            long diffSum = (long) nums[i + 1] - nums[i - 1];
            if (diffSum % 2 == 0) {
                long d = diffSum / 2;
                int leftLen = (i - 2 >= 0 && (long) nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                int rightLen = (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                ans = Math.max(ans, leftLen + rightLen + 1);
            }
        }

        return ans;
    }
}
