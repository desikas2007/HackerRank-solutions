# Swap Nodes in Pairs

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a linked list, swap every two adjacent nodes and return its head. You must solve the problem without modifying the values in the list's nodes (i.e., only nodes themselves may be changed.)

 

 **Example 1:** 

 **Input:** head = [1,2,3,4]

 **Output:** [2,1,4,3]

 **Explanation:** 

 **Example 2:** 

 **Input:** head = []

 **Output:** []

 **Example 3:** 

 **Input:** head = [1]

 **Output:** [1]

 **Example 4:** 

 **Input:** head = [1,2,3]

 **Output:** [2,1,3]

 

 **Constraints:** 

- The number of nodes in the list is in the range `[0, 100]`.
- `0 <= Node.val <= 100`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.7 MB (beats 25.17%)  
**Submitted:** 2026-12-22T06:55:29.645Z  

```java
class Solution {
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        // Find tail and calculate size
        ListNode tail = head;
        int size = 1;
        while (tail.next != null) {
            tail = tail.next;
            size++;
        }

        ListNode prev = null;
        ListNode curr = head;

        // Loop through pairs using size / 2
        for (int i = 0; i < size / 2; i++) {
            ListNode first = curr;
            ListNode second = curr.next;

            // Swap the pair
            first.next = second.next;
            second.next = first;

            // Update head for the very first pair, otherwise link previous pair
            if (prev == null) {
                head = second;
            } else {
                prev.next = second;
            }

            // Update tail if the last pair was swapped
            if (first.next == null) {
                tail = first;
            }

            // Move pointers forward for the next pair
            prev = first;
            curr = first.next;
        }

        return head;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/swap-nodes-in-pairs/)