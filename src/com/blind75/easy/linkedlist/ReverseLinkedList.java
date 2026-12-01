package com.blind75.easy.linkedlist;

/*
Given the head of a singly linked list, reverse the list, and return the reversed list.
 */
public class ReverseLinkedList {

    public ListNode reverseList(ListNode head){
        if(head==null) return null;
        ListNode n2 = head.next;
        ListNode n3 = n2!=null?n2.next:null;
        head.next=null;
        while (n2!=null){
            n2.next=head;
            head=n2;
            n2=n3;
            if(n3!=null) n3=n3.next;
        }
        return head;
    }

//    public ListNode reverseList(ListNode head) {
//        ListNode prev = null;
//        ListNode current = head;
//
//        while (current != null) {
//            ListNode nextTemp = current.next;
//            current.next = prev;
//            prev = current;
//            current = nextTemp;
//        }
//
//        return prev;
//    }

}
