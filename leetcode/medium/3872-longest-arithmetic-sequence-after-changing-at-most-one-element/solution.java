class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            left[i] = (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) ? left[i - 1] + 1 : 2;
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            right[i] = (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) ? right[i + 1] + 1 : 2;
        }

        int ans = Math.max(right[1] + 1, left[n - 2] + 1);

        for (int i = 1; i < n - 1; i++) {
            ans = Math.max(ans, Math.max(left[i - 1], right[i + 1]) + 1);

            long diff = (long) nums[i + 1] - nums[i - 1];
            if (diff % 2 == 0) {
                long d = diff / 2;
                int l = (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                int r = (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                ans = Math.max(ans, l + r + 1);
            }
        }

        return ans;
    }
}
