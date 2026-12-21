/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        List<ListNode> allNodes = new ArrayList<>();

        // 1. Collect every node from all k lists
        for (ListNode head : lists) {
            while (head != null) {
                allNodes.add(head);
                head = head.next;
            }
        }

        if (allNodes.isEmpty()) {
            return null;
        }

        // 2. Sort all nodes by their value
        allNodes.sort((a, b) -> Integer.compare(a.val, b.val));

        // 3. Reconnect the .next pointers in sorted order
        for (int i = 0; i < allNodes.size() - 1; i++) {
            allNodes.get(i).next = allNodes.get(i + 1);
        }
        // Crucial: Terminate the last node so it doesn't form a cycle!
        allNodes.get(allNodes.size() - 1).next = null;

        return allNodes.get(0);
    }
}
