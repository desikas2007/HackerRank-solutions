# Total Appeal of A String

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

The **appeal** of a string is the number of **distinct** characters found in the string.

- For example, the appeal of `"abbca"` is `3` because it has `3` distinct characters: `'a'`, `'b'`, and `'c'`.

Given a string `s`, return *the **total appeal of all of its** substrings **.*** 

A **substring** is a contiguous sequence of characters within a string.

 

Original
Java
 **Example 1:** 

```
Input: s = "abbca"
Output: 28
Explanation: The following are the substrings of "abbca":
- Substrings of length 1: "a", "b", "b", "c", "a" have an appeal of 1, 1, 1, 1, and 1 respectively. The sum is 5.
- Substrings of length 2: "ab", "bb", "bc", "ca" have an appeal of 2, 1, 2, and 2 respectively. The sum is 7.
- Substrings of length 3: "abb", "bbc", "bca" have an appeal of 2, 2, and 3 respectively. The sum is 7.
- Substrings of length 4: "abbc", "bbca" have an appeal of 3 and 3 respectively. The sum is 6.
- Substrings of length 5: "abbca" has an appeal of 3. The sum is 3.
The total sum is 5 + 7 + 7 + 6 + 3 = 28.

```

 **Example 2:** 

```
Input: s = "code"
Output: 20
Explanation: The following are the substrings of "code":
- Substrings of length 1: "c", "o", "d", "e" have an appeal of 1, 1, 1, and 1 respectively. The sum is 4.
- Substrings of length 2: "co", "od", "de" have an appeal of 2, 2, and 2 respectively. The sum is 6.
- Substrings of length 3: "cod", "ode" have an appeal of 3 and 3 respectively. The sum is 6.
- Substrings of length 4: "code" has an appeal of 4. The sum is 4.
The total sum is 4 + 6 + 6 + 4 = 20.

```

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s` consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 61.86%)  
**Memory:** 46.3 MB (beats 76.29%)  
**Submitted:** 2026-12-23T09:25:02.785Z  

```java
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

```

---

[View on LeetCode](https://leetcode.com/problems/total-appeal-of-a-string/)