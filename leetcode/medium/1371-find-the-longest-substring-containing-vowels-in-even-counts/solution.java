class Solution {
    public int findTheLongestSubstring(String s) {
        int[] firstIndex = new int[32];
        for (int i = 0; i < 32; i++) {
            firstIndex[i] = -2;
        }
        firstIndex[0] = -1;
        int mask = 0;
        int maxlen = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'a') mask ^= (1 << 0);
            else if (ch == 'e') mask ^= (1 << 1);
            else if (ch == 'i') mask ^= (1 << 2);
            else if (ch == 'o') mask ^= (1 << 3);
            else if (ch == 'u') mask ^= (1 << 4);
            if (firstIndex[mask] == -2) {
                firstIndex[mask] = i;
            } else {
                int len = i - firstIndex[mask];
                if (len > maxlen) {
                    maxlen = len;
                }
            }
        }
        return maxlen;
    }
}
