# Longest Consecutive Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an unsorted array of integers `nums`, return *the length of the longest consecutive elements sequence.* 

You must write an algorithm that runs in `O(n)` time.

 

Original
Java
 **Example 1:** 

```
Input: nums = [100,4,200,1,3,2]
Output: 4
Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.

```

 **Example 2:** 

```
Input: nums = [0,3,7,2,5,8,4,6,0,1]
Output: 9

```

 **Example 3:** 

```
Input: nums = [1,0,1,2]
Output: 3

```

 

 **Constraints:** 

- `0 <= nums.length <= 105`
- `-109 <= nums[i] <= 109`

## Solution

**Language:** Java  
**Runtime:** 32 ms (beats 52.06%)  
**Memory:** 95.2 MB (beats 41.20%)  
**Submitted:** 2026-12-17T06:22:43.654Z  

```java
class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }
        
        int max = 0;
        
        for (int num : numSet) {
            // Only start counting if 'num' is the beginning of a sequence
            if (!numSet.contains(num - 1)) {
                int count = 0;
                int curr = num;
                
                while (numSet.contains(curr)) {
                    count++;
                    curr++;
                }
                
                max = Math.max(count, max);
            }
        }
        
        return max; // Added return statement
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/longest-consecutive-sequence/)