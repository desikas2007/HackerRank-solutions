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
