public class Solution {
    public int lengthOfLongestSubstring(String s) {
        String current = "";
        int longest = 0;
        for (char c : s.toCharArray()) {
            current = current.substring(current.indexOf(c) + 1) + c;
            longest = Math.max(longest, current.length());
        }
        return longest;
    }
}
