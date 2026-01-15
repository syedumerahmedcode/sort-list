public class Solution {

    public ListNode sortList(ListNode head) {
        /**
         * Checking for edge case
         */
        if (head == null || head.next == null) {
            return head;
        }
        /**
         * Split the list in two halves
         */
        ListNode mid = getMid(head);
        ListNode left = sortList(head);
        ListNode right = sortList(mid);

        // Merge the sorted halves
        return merge(left, right);
    }

    private ListNode getMid(ListNode head) {
        /**
         * Here we use fast and slow pointer approach.
         * 
         * The Fast and Slow Pointer Method is a technique often used in linked lists
         * and arrays to solve problems that involve searching for cycles, finding the
         * middle element, or detecting duplicates. Essentially, you maintain two
         * pointers that move at different speeds—one moves slowly (by one step) and the
         * other moves quickly (by two steps).
         * 
         * How It Works
         * 
         * Initialization: Start both pointers at the head of the list or array.
         * Moving the Pointers:
         * - Move the slow pointer one step at a time.
         * - Move the fast pointer two steps at a time.
         * Termination: If the fast pointer reaches the end, or if the fast pointer and
         * the slow pointer meet, the method can terminate.
         * 
         */

        ListNode prev = null;
        while (head != null && head.next != null) {
            // slow pointer
            prev = (prev == null) ? head : prev.next;
            // fast pointer
            head = head.next.next;
        }
        ListNode mid = prev.next;
        prev.next = null; // Split the list into two halves
        return mid;

        /*
         * if (head == null)
         * return null;
         * 
         * ListNode slow = head;
         * ListNode fast = head;
         * 
         * // Loop until fast pointer reaches the end
         * while (fast != null && fast.next != null) {
         * slow = slow.next; // Move slow pointer by 1
         * fast = fast.next.next; // Move fast pointer by 2
         * }
         * return slow; // Slow pointer now points to the midpoint
         */

    }

    /**
     * Mereges two sorted lists using merge sort
     * 
     * @param list1
     * @param list2
     * @return
     */
    private ListNode merge(ListNode list1, ListNode list2) {
        /**
         * We declare a couple of variables in order to keep track of different
         * pointers.
         */
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }
        /**
         * Append the remaining nodes of list1 or list2
         * 
         */
        tail.next = (list1 != null) ? list1 : list2;

        return dummy.next;
    }

    // Helper function to print the list
    public void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }

}