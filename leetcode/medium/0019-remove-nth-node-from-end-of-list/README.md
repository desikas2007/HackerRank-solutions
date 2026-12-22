# Remove Nth Node From End of List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `head` of a linked list, remove the `nth` node from the end of the list and return its head.

 

 **Example 1:** 

```
Input: head = [1,2,3,4,5], n = 2
Output: [1,2,3,5]

```

 **Example 2:** 

```
Input: head = [1], n = 1
Output: []

```

 **Example 3:** 

```
Input: head = [1,2], n = 1
Output: [1]

```

 

 **Constraints:** 

- The number of nodes in the list is `sz`.
- `1 <= sz <= 30`
- `0 <= Node.val <= 100`
- `1 <= n <= sz`

 

 **Follow up:** Could you do this in one pass?

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 43.1 MB (beats 17.40%)  
**Submitted:** 2026-12-22T06:45:32.456Z  

```java
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null) {
            return null;
        }

        // Find tail and calculate size
        ListNode tail = head;
        int size = 1;
        while (tail.next != null) {
            tail = tail.next;
            size++;
        }

        // Case 1: Removing the first node (head)
        if (n == size) {
            head = head.next;
            size--;
            if (size == 0) {
                tail = null;
            }
            return head;
        }

        // Case 2: Removing a middle node or the last node (tail)
        int steps = size - n;
        ListNode temp = head;
        for (int i = 1; i < steps; i++) {
            temp = temp.next;
        }

        // If removing the last node, update tail
        if (temp.next == tail) {
            tail = temp;
        }

        // Unlink the target node and decrement size
        temp.next = temp.next.next;
        size--;

        return head;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)