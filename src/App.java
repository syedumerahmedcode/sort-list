public class App {
    public static void main(String[] args) throws Exception {
        /**
         * Given the head of a linked list, return the list after sorting it in
         * ascending order.
         * 
         * 
         * 
         * Example 1:
         * 
         * Input: head = [4,2,1,3]
         * Output: [1,2,3,4]
         * 
         * Example 2:
         * 
         * Input: head = [-1,5,3,4,0]
         * Output: [-1,0,3,4,5]
         * 
         * Example 3:
         * 
         * Input: head = []
         * Output: []
         * 
         */
        System.out.println("Hello, World!");

        Solution solution = new Solution();
        ListNode head = new ListNode(4);
        head.next = new ListNode(2);
        head.next.next = new ListNode(1);
        head.next.next.next = new ListNode(3);

        System.out.println("Original List:");
        solution.printList(head);

        head = solution.sortList(head);
        System.out.println("Sorted List:");
        solution.printList(head);
    }
}
