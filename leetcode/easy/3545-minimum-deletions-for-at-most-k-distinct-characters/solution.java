import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        // Count frequency of each character
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (freq[idx] == 0) {
                distinct++;
            }
            freq[idx]++;
        }

        // If already within limit, no deletions needed
        if (distinct <= k) {
            return 0;
        }

        // Sort frequencies in ascending order
        Arrays.sort(freq);

        int deletions = 0;
        int toRemove = distinct - k;

        // Remove the characters with the smallest frequencies
        for (int i = 0; i < 26 && toRemove > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                toRemove--;
            }
        }

        return deletions;
    }
}
