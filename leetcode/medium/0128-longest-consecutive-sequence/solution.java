class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }
        
        int max = 0;
        
        for (int num : numSet) {
            // Only start counting if 'num' is the beginning of a sequence
            if (!numSet.contains(num - 1)) {
                int count = 0;
                int curr = num;
                
                while (numSet.contains(curr)) {
                    count++;
                    curr++;
                }
                
                max = Math.max(count, max);
            }
        }
        
        return max; // Added return statement
    }
}
