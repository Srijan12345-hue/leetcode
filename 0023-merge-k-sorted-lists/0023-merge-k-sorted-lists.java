class Solution {
    public ListNode mergeKLists(ListNode[] lists) {

        // Store ListNode objects in the Min Heap
        PriorityQueue<ListNode> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));

        // Add the first node of every list
        for (ListNode node : lists) {
            if (node != null) {
                pq.offer(node);
            }
        }

        ListNode dum = new ListNode(0);
        ListNode tail = dum;

        while (!pq.isEmpty()) {

            // Get the node with the smallest value
            ListNode curr = pq.poll();

            // Attach it to the merged list
            tail.next = curr;
            tail = curr;

            // Add the next node from the same list
            if (curr.next != null) {
                pq.offer(curr.next);
            }
        }

        tail.next = null;

        return dum.next;
    }
}