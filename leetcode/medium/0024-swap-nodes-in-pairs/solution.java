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
