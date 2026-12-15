import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long limit = 100000L;

        long option1 = (long) nums[n - 1] * nums[n - 2] * limit;
        long option2 = (long) nums[0] * nums[1] * limit;
        long option3 = (long) nums[0] * nums[n - 1] * (-limit);

        return Math.max(option1, Math.max(option2, option3));
    }
}
