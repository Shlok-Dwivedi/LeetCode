class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) {
            return null;
        }

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        ListNode temp = head;

        while (temp != null) {
            if (!seen.add(temp.val)) {
                duplicates.add(temp.val);
            }
            temp = temp.next;
        }

        ListNode prev = null;
        temp = head;

        while (temp != null) {
            if (duplicates.contains(temp.val)) {
                if (prev != null) {
                    prev.next = temp.next;
                }
            } else {
                if (prev == null) {
                    head = temp;
                }
                prev = temp;
            }
            temp = temp.next;
        }
        return (prev == null) ? null : head;
    }
}
