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
**Runtime:** 13 ms (beats 86.47%)  
**Memory:** 47.1 MB (beats 57.49%)  
**Submitted:** 2026-12-14T08:00:26.449Z  

```java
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

```

---

[View on LeetCode](https://leetcode.com/problems/find-the-longest-substring-containing-vowels-in-even-counts/)