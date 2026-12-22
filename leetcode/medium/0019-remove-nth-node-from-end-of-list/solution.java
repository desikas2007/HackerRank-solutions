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
