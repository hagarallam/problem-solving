public class ReverseList {

    public static void main(String[] args) {

        ListNode head4 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        printList(reverseList2(head4));
    }


    public static ListNode reverseList2(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        ListNode next = null;

        while(current!=null){
           next = current.next;
           current.next = prev;
           prev = current;
           current = next;

        }
        return prev;
    }


    public static ListNode reverseList(ListNode head) {
        ListNode prev = new ListNode(head.val,head.next);
        if(head.next==null) return new ListNode(head.val,head.next);
        ListNode next = reverseList(head.next);
        head.next = new ListNode(prev.val,prev.next);
        head.val = next.val;
        return head.next;
    }

    public static void printList(ListNode head) {
        ListNode current = head;
        System.out.print("[");
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) {
                System.out.print(", ");
            }
            current = current.next;
        }
        System.out.println("]");
    }

}

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }


}
