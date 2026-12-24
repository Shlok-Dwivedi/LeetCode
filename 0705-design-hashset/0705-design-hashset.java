class MyHashSet {
    private static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    private static final int SIZE = 1009;
    private ListNode[] buckets;

    public MyHashSet() {
        buckets = new ListNode[SIZE];
    }

    private int hash(int key) {
        return key % SIZE;
    }

    public void add(int key) {
        int index = hash(key);
        if (buckets[index] == null) {
            buckets[index] = new ListNode(key);
            return;
        }

        ListNode curr = buckets[index];
        while (true) {
            if (curr.val == key) {
                return;
            }
            if (curr.next == null) {
                break;
            }
            curr = curr.next;
        }
        curr.next = new ListNode(key);
    }

    public void remove(int key) {
        int index = hash(key);
        ListNode curr = buckets[index];
        ListNode prev = null;

        while (curr != null) {
            if (curr.val == key) {
                if (prev == null) {
                    buckets[index] = curr.next;
                } else {
                    prev.next = curr.next;
                }
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }

    public boolean contains(int key) {
        int index = hash(key);
        ListNode curr = buckets[index];

        while (curr != null) {
            if (curr.val == key) {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }
}
