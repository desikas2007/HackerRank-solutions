import java.util.Arrays;

class Solution {
    public int findTheLongestSubstring(String s) {
        int[] firstSeen = new int[32];
        Arrays.fill(firstSeen, -2);
        firstSeen[0] = -1;
        
        int mask = 0;
        int maxLen = 0;
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            if (ch == 'a') mask ^= 1;
            else if (ch == 'e') mask ^= 2;
            else if (ch == 'i') mask ^= 4;
            else if (ch == 'o') mask ^= 8;
            else if (ch == 'u') mask ^= 16;
            
            if (firstSeen[mask] != -2) {
                maxLen = Math.max(maxLen, i - firstSeen[mask]);
            } else {
                firstSeen[mask] = i;
            }
        }
        
        return maxLen;
    }
}
