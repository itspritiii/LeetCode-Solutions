class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode result = new ListNode(0);
        ListNode current = result;
        int carry = 0;

        do {
            int total = carry;

            if (l1 != null) {
                total += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                total += l2.val;
                l2 = l2.next;
            }

            current.next = new ListNode(total % 10);
            current = current.next;

            carry = total / 10;

        } while (l1 != null || l2 != null || carry != 0);

        return result.next;
    }
}
