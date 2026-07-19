package org.example.LinkedList;

public class CLL {
    Node head;
    Node tail;
    public void insertFirst(int val){
        Node n=new Node(val);
        if (head==null){
            head=n;
            tail=n;
            return;
        }
        tail.next=n;
        n.next=head;
        tail=n;
    }
    public void delete(int val) {
        if (head.val==val){
            tail.next=head.next;
        }

    }
    public void display(){
        Node n=head;
        do {
            System.out.print(n.val + " -> ");
            n=n.next;
        } while(n!=head);
        System.out.print(n.val);
    }

    static class Node {
        int val;
        Node next;
        public Node(int val){
            this.val=val;
        }
    }
}
