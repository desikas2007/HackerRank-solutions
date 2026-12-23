import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        long totalAppeal = 0;
        long currentAppeal = 0;
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        for (int i = 0; i < s.length(); i++) {
            int charIndex = s.charAt(i) - 'a';
            
            // Number of new substrings ending at i where s.charAt(i) is unique
            currentAppeal += (i - lastSeen[charIndex]);
            
            totalAppeal += currentAppeal;
            lastSeen[charIndex] = i;
        }

        return totalAppeal;
    }
}
