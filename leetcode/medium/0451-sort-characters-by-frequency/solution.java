import java.util.*;

class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        List<Character>[] buckets = new List[s.length() + 1];
        for (char c : freq.keySet()) {
            int count = freq.get(c);
            if (buckets[count] == null) {
                buckets[count] = new ArrayList<>();
            }
            buckets[count].add(c);
        }

        StringBuilder sb = new StringBuilder();
        for (int count = buckets.length - 1; count > 0; count--) {
            if (buckets[count] != null) {
                for (char c : buckets[count]) {
                    for (int i = 0; i < count; i++) {
                        sb.append(c);
                    }
                }
            }
        }

        return sb.toString();
    }
}
