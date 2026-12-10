# Find the Longest Substring Containing Vowels in Even Counts

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the string `s`, return the size of the longest substring containing each vowel an even number of times. That is, 'a', 'e', 'i', 'o', and 'u' must appear an even number of times.

 

Original
Java
 **Example 1:** 

```
Input: s = "eleetminicoworoep"
Output: 13
Explanation: The longest substring is "leetminicowor" which contains two each of the vowels: e, i and o and zero of the vowels: a and u.

```

 **Example 2:** 

```
Input: s = "leetcodeisgreat"
Output: 5
Explanation: The longest substring is "leetc" which contains two e's.

```

 **Example 3:** 

```
Input: s = "bcbcbc"
Output: 6
Explanation: In this case, the given string "bcbcbc" is the longest because all vowels: a, e, i, o and u appear zero times.

```

 

 **Constraints:** 

- 1 <= s.length <= 5 x 10^5
- s contains only lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 13 ms (beats 84.77%)  
**Memory:** 47.1 MB (beats 50.76%)  
**Submitted:** 2026-12-10T10:14:38.035Z  

```java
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

```

---

[View on LeetCode](https://leetcode.com/problems/find-the-longest-substring-containing-vowels-in-even-counts/)