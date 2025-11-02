public class MergeTwoSortedLists {

    public static void main(String[] args) {
        ListNode listNode1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode listNode2 = new ListNode(1, new ListNode(3, new ListNode(4)));
        ReverseList.printList(mergeTwoLists(listNode1,listNode2));
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1==null && list2==null )return null;
        if(list1==null && list2!=null )return list2;
        if(list1!=null && list2==null) return list1;
        if(list1.val<=list2.val){
            list1.next = mergeTwoLists(list1.next,list2);
            return list1;
        }
        else{
            list2.next = mergeTwoLists(list1,list2.next);
            return list2;
        }
    }

}

