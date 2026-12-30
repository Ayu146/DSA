class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        int length = 0;
        ListNode curr = head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        while (curr != null) {
            length++;
            curr = curr.next;
        }

        // Reach the node before left
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        curr = prev.next;

        // Reverse the required portion
        for (int j = 0; j < right - left; j++) {

            ListNode next = curr.next;

            curr.next = next.next;

            next.next = prev.next;

            prev.next = next;
        }

        return dummy.next;
    }
}