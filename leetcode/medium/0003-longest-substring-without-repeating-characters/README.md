# Longest Substring Without Repeating Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, find the length of the  **longest**   **substring**  without duplicate characters.

 

Original
Java
 **Example 1:** 

```
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

```

 **Example 2:** 

```
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

```

 **Example 3:** 

```
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

```

 

 **Constraints:** 

- 0 <= s.length <= 105
- s consists of English letters, digits, symbols and spaces.

## Solution

**Language:** Java  
**Runtime:** 76 ms (beats 19.16%)  
**Memory:** 49.7 MB (beats 6.26%)  
**Submitted:** 2026-12-14T06:36:52.547Z  

```java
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

```

---

[View on LeetCode](https://leetcode.com/problems/longest-substring-without-repeating-characters/)