class Solution {
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode c = head;
        ListNode prevTail = null;
        head = c.next;
        while (c != null && c.next != null) {
            ListNode n = c.next;
            c.next = n.next;
            n.next = c;
            if (prevTail != null) {
                prevTail.next = n;
            }
            prevTail = c;
            c = c.next;
        }

        return head;
    }
}
