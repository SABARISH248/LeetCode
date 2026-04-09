class Solution {
    public ListNode middleNode(ListNode head) {
        // Create a built-in Java ArrayList to store the nodes
        ArrayList<ListNode> list = new ArrayList<>();
        
        // 1. Manually add nodes to the ArrayList
        ListNode current = head;
        while (current != null) {
            list.add(current);
            current = current.next;
        }
        
        // 2. Use built-in .get() and .size() to find the middle
        // The middle index is size / 2
        return list.get(list.size() / 2);
    }
}