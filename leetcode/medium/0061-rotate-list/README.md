# Rotate List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `head` of a linked list, rotate the list to the right by `k` places.

 

 **Example 1:** 

```
Input: head = [1,2,3,4,5], k = 2
Output: [4,5,1,2,3]

```

 **Example 2:** 

```
Input: head = [0,1,2], k = 4
Output: [2,0,1]

```

 

 **Constraints:** 

- The number of nodes in the list is in the range `[0, 500]`.
- `-100 <= Node.val <= 100`
- `0 <= k <= 2 * 109`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 43.7 MB (beats 56.00%)  
**Submitted:** 2026-12-22T06:58:32.697Z  

```java
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Find tail and calculate size
        ListNode tail = head;
        int size = 1;
        while (tail.next != null) {
            tail = tail.next;
            size++;
        }

        // Handle cases where k is larger than size
        k = k % size;
        if (k == 0) {
            return head;
        }

        // Connect tail to head to form a circular list
        tail.next = head;

        // Find the new tail at (size - k) position
        int steps = size - k;
        ListNode newTail = head;
        for (int i = 1; i < steps; i++) {
            newTail = newTail.next;
        }

        // Update head and tail, then break the circle
        head = newTail.next;
        newTail.next = null;
        tail = newTail;

        return head;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/rotate-list/)