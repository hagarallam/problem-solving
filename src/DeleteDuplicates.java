public class DeleteDuplicates {

    public static void main(String[] args) {
        printLinkedList(deleteDuplicates(new ListNode(1,new ListNode(1,new ListNode(2,new ListNode(3,new ListNode(3)))))));
    }


    public static ListNode deleteDuplicates(ListNode head) {
       ListNode current = head;
       while(current!=null && current.next!=null){
           if(current.val==current.next.val){
               current.next = current.next.next;
           }else{
               current = current.next;
           }
       }

       return head;
    }


    public static class ListNode {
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

    // Helper method to print a linked list
    public static void printLinkedList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
}
