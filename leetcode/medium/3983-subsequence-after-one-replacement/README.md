# Subsequence After One Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two strings `s` and `t` consisting of lowercase English letters.

You may choose  **at most**  one index in `s` and replace the character at that index with any lowercase English letter.

Return `true` if it is possible to make `s` a subsequence of `t`; otherwise, return `false`.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "cat", t = "chat"

 **Output:**  true

 **Explanation:** 

- Replace s[1] from 'a' to 'h'. The resulting string is "cht".
- "cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in order.

 **Example 2:** 

 **Input:**  s = "plane", t = "apple"

 **Output:**  false

 **Explanation:** 

- The characters 'p', 'l', and 'e' can be matched in t, but the remaining characters cannot be matched while preserving the required order.
- Even after replacing any one character in s, it is impossible to make s a subsequence of t.

 

 **Constraints:** 

- 1 <= s.length, t.length <= 105
- s and t consist only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 18 ms (beats 52.94%)  
**Memory:** 47.4 MB (beats 57.35%)  
**Submitted:** 2026-12-11T08:49:25.386Z  

```java
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }

        int[] left = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == m) {
                left[i] = m;
            } else {
                left[i] = j;
                j++;
            }
        }

        if (left[n - 1] < m) {
            return true;
        }

        int[] right = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j;
                j--;
            }
        }

        for (int k = 0; k < n; k++) {
            int prevEnd = (k == 0) ? -1 : left[k - 1];
            int nextStart = (k == n - 1) ? m : right[k + 1];

            if (prevEnd + 1 < nextStart) {
                return true;
            }
        }

        return false;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/subsequence-after-one-replacement/)