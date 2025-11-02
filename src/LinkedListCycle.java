import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LinkedListCycle   {

    public static void main(String[] args) {

        int[] values = {-21, 10, 17, 8, 4, 26, 5, 35, 33, -7, -16, 27, -12, 6, 29, -12, 5, 9, 20, 14, 14, 2, 13, -24, 21, 23, -21, 5};

        ListNode head = createLinkedList(values);
        head.next.next = head.next;
        System.out.println(hasCycle(head));
    }
    // Helper method to create a linked list from an array
    public static ListNode createLinkedList(int[] values) {
        if (values.length == 0) return null;

        ListNode head = new ListNode(values[0]);
        ListNode current = head;

        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }

        return head;
    }
    public static boolean hasCycle(ListNode head) {
        List<ListNode> list = new ArrayList<>();
        while(head!=null) {
            if(!list.contains(head)) list.add(head);
            else return true;

            head = head.next;
        }
        return false;
    }
}



