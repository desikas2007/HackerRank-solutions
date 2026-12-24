class Solution {
    public int maxSubArray(int[] nums) {
        int maxsums = nums[0];
        int currsums = 0;
        for (int num :nums){
            currsums = Math.max(num,currsums + num);
            maxsums  = Math.max(maxsums,currsums);
        }
        return maxsums;
    }
}