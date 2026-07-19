package org.example.LinkedList;

public class LinkedListSingle {
    private static class Node {
        int data;
        Node next;
        Node tail;

        Node() {
        }

        Node(int val) {
            this.data = val;
        }

        Node(int val, Node next) {
            this.data = val;
            this.next = next;
        }
    }
    public static boolean isPalindrome(Node head) {
        // code here
        int size=0;
        Node node=head;
        while(node.next!=null) {
            node=node.next;
            size++;
        }
        size+=1;
        Node mid=getMidNode(head);
        head=reverseBetween(head,size/2,size);node=head;mid=getMidNode(head);
        if(size%2!=0){
            while(mid!=null){
                if (mid.data!=node.data){
                    return false;
                }
                mid=mid.next;
                node=node.next;
            }
        } else {
            mid=mid.next;
            while(node!=mid && mid!=null) {
                if (node.data!=mid.data){
                    return false;
                }
                mid=mid.next;
                node=node.next;
            }
        }
        head=reverseBetween(head,size/2,size);
        return true;
    }
    static Node getMidNode(Node head){
        Node s=head;Node f=head;
        while(f!=null && f.next!=null){
            s=s.next;
            f=f.next.next;
        }
        return s;
    }
    static Node reverseBetween(Node head, int left, int right) {
        if (head==null || head.next==null || left==right){
            return head;
        }
        Node dummy = new Node(0);
        dummy.next=head;
        Node prev=dummy;
        for (int i=0;i<=left;i++){
            prev=prev.next;
        }
        Node curr=prev.next;Node nx;
        for (int i=0;curr.next!=null && i<right-left;i++){
            nx=curr.next;
            curr.next=nx.next;
            nx.next=prev.next;
            prev.next=nx;
        }
        head=dummy.next;
        return head;
    }
    static Node reverseList(Node head){
        if(head==null || head.next==null){
            return head;
        }
        Node node=null;
        Node curr=head;
        Node nx=curr.next;
        while(curr!=null){
            curr.next=node;
            node=curr;
            curr=nx;
            if (nx!=null){
                nx=nx.next;
            }
        }
        return node;
    }
    public static Node removeLoop(Node head) {
        // code here
        if (head==null || head.next==null){
            return null;
        }
        Node pos=head;Node s=head;Node f=head;
        while(f!=null && f.next!=null){
            pos=s;
            s=s.next;
            f=f.next.next;
            if (s==null || f==null){
                return null;
            }
            if (s==f){
                break;
            }
        }
        s=head;
        if (s==f && f==head){
            pos.next=null;
            return head;
        }
        while(s!=f) {
            pos=f;
            s=s.next;
            f=f.next;
        }
        pos.next=null;
        return pos;
    }
    public static Node addTwoLists(Node head1, Node head2) {
        // code here
        Node node1 = head1;
        Node node2 = head2;
        int h = 0, l = 0;
        int sum1 = 0;
        int sum2 = 0;
        int size1 = 0, size2 = 0;
        while (node1 != null) {
            sum1+=(node1.data * (int)Math.pow(10,h));
            h++;
            node1 = node1.next;
            size1++;
        }
        while (node2 != null) {
            sum2+=(node2.data * (int)Math.pow(10,l));
            l++;
            node2 = node2.next;
            size2++;
        }
        StringBuilder s = new StringBuilder(String.valueOf(sum1));
        StringBuilder s1 = new StringBuilder(String.valueOf(sum2));
        s.reverse();
        s1.reverse();
        size1 = Integer.parseInt(s.toString());
        size2 = Integer.parseInt(s1.toString());
        size1 += size2;
        node1 = head1;
        node2 = head2;
        if (h >= l && size1 / (int) Math.pow(10, h-1)<=9) {
            while (node1 != null) {
                node1.data = size1 / ((int) Math.pow(10, h-1));
                size1 %= (int) Math.pow(10, h-1);
                h--;
                node1 = node1.next;
            }
            return head1;
        } else if (size1 / (int) Math.pow(10, l-1)<=9){
            while (node2 != null) {
                node2.data = size1 / ((int) Math.pow(10, l-1));
                size1 %= (int) Math.pow(10, l-1);
                l--;
                node2 = node2.next;
            }
            return head2;
        } else if (l>h && size1 / (int) Math.pow(10, l-1)>9) {
            while (node2 != null) {
                node2.data = size1 / ((int) Math.pow(10, l));
                size1 %= (int) Math.pow(10, l);
                l--;
                if (node2.next==null && size1>0){
                    node2.next=new Node(size1 / ((int) Math.pow(10, l)));
                    node2=node2.next;
                }
                node2=node2.next;
            }
            return head2;
        } else {
            while (node1 != null) {
                node1.data = size1 / ((int) Math.pow(10, h));
                size1 %= (int) Math.pow(10, h);
                h--;
                if (node1.next==null && size1>0){
                    node1.next=new Node(size1 / ((int) Math.pow(10, l)));
                    node1=node1.next;
                }
                node1=node1.next;
            }
            return head1;
        }
    }
    public static void main(String[] args) {
        Node l2=new Node(9);
        Node head=l2;Node node=l2;
        l2.next=new Node(9);
        l2=l2.next;
        l2.next=new Node(9);
        l2=l2.next;
        l2.next=new Node(9);
        l2.next=node;
        Node l1=new Node(9);
        Node head1=l1;
        l1.next=new Node(9);
        l1=l1.next;
        l1.next=new Node(9);
//        l1=l1.next;
//        l1.next=new Node(9);
        System.out.println(removeLoop(head));
        System.out.println(addTwoLists(head,head1));
    }
}
