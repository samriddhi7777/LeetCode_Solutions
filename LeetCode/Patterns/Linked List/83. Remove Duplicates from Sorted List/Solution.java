class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        // if list is empty, return head
        if (head == null) return null;

        ListNode current = head;

        while (current.next != null) {
            if (current.val == current.next.val) {
                // skip the duplicate node
                current.next = current.next.next;
            } else {
                // move to next node
                current = current.next;
            }
        }

        return head;
    }
}
