package org.example.LinkedList;

public class DLL {
    Node head;
    public void insertFirst(int val){
        Node n=new Node(val);
        n.next=head;n.prev=null;
        if (head!=null){
            head.prev=n;
        }
        head=n;
    }
    public void insertLast(Node head, int val){
        Node n=new Node(val);n.next=null;
        Node last=head;
        while(last.next!=null){
            last=last.next;
        }
        last.next=n;
        n.prev=last;
    }
    public Node find(int val, Node head){
        Node n=head;
        while(n.next!=null){
            if (n.val==val){
                return n;
            }
            n=n.next;
        }
        return null;
    }
    public void insert(int val, int ele){
        Node curr=find(ele,head);Node n=new Node(val);
        if (curr==null){
            return;
        }
        n.next=curr.next;
        n.prev=curr;
        curr.next=n;
        n.next.prev=n;
    }
    public void display(){
        Node last=head;
        while(last!=null){
            System.out.print(last.val + " -> ");
            last=last.next;
        }
        System.out.println("END");
    }
    public static class Node {
        int val;
        Node prev;
        Node next;
        public Node(int val){
            this.val=val;
        }
    }

}


