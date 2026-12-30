# Kth Distinct String in an Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A **distinct string** is a string that is present only **once** in an array.

Given an array of strings `arr`, and an integer `k`, return *the* `kth` ***distinct string** present in* `arr`. If there are **fewer** than `k` distinct strings, return *an **empty string*** `""`.

Note that the strings are considered in the **order in which they appear** in the array.

 

Original
Java
 **Example 1:** 

```
Input: arr = ["d","b","c","b","c","a"], k = 2
Output: "a"
Explanation:
The only distinct strings in arr are "d" and "a".
"d" appears 1st, so it is the 1st distinct string.
"a" appears 2nd, so it is the 2nd distinct string.
Since k == 2, "a" is returned. 

```

 **Example 2:** 

```
Input: arr = ["aaa","aa","a"], k = 1
Output: "aaa"
Explanation:
All strings in arr are distinct, so the 1st string "aaa" is returned.

```

 **Example 3:** 

```
Input: arr = ["a","b","a"], k = 3
Output: ""
Explanation:
The only distinct string is "b". Since there are fewer than 3 distinct strings, we return an empty string "".

```

 

 **Constraints:** 

- `1 <= k <= arr.length <= 1000`
- `1 <= arr[i].length <= 5`
- `arr[i]` consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 77.02%)  
**Memory:** 45.6 MB (beats 70.78%)  
**Submitted:** 2026-12-30T04:04:58.663Z  

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> countMap = new HashMap<>();
        
        // 1. Count occurrences of each string
        for (String str : arr) {
            countMap.put(str, countMap.getOrDefault(str, 0) + 1);
        }
        
        // 2. Find the kth string with a count of 1 in original order
        for (String str : arr) {
            if (countMap.get(str) == 1) {
                k--;
                if (k == 0) {
                    return str;
                }
            }
        }
        
        return "";
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/kth-distinct-string-in-an-array/)