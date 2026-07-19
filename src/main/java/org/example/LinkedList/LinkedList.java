package org.example.LinkedList;


import java.util.Objects;

public class LinkedList {
    private static class ListNode {
        int val;
        ListNode next;
        ListNode tail;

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
    public static void main(String[] args) {
        ListNode l1=new ListNode(3);
        ListNode l2=new ListNode(2);
        ListNode head2=l2;ListNode node=l2;
        l1.next=new ListNode(9);
        l2.next=new ListNode(8);
        l2=l2.next;
        l2.next=new ListNode(9);
        l2=l2.next;
        l2.next=new ListNode(10);
       // node=l2;
        l2=l2.next;
        l2.next=node;
//        l2=l2.next;
//        l2.next=new ListNode(12);
//        l2=l2.next;
//        l2.next=new ListNode(14);
     //   l2.next=node;
//        reverseBetween(head2,1,7);
//        reverseKGroup(l2,2);
//        rearrange(l2);
//        rotateRight(l2,250000);
//        ListNode h1=reverseList(l2);
        System.out.println(hasCycle(l2));
        System.out.println(lengthOfCycle(l2));
        System.out.println(Objects.requireNonNull(firstCycleNode(head2)).val);
//        while (node.next!=null){
//            System.out.print(node.val + " ");
//            node=node.next;
//        }
//        System.out.println("");
        //removeDuplicates(head2,head2.next);node=head2;
//        while (node.next!=null){
//            System.out.print(node.val + " ");
//            node=node.next;
//        }
//        ListNode n= mergeSortedLists(l1,l2);
//        while (n!=null){
//            System.out.print(n.val + " ");
//            n=n.next;
//        }
        //l1=insert(5,0,l1);
        //System.out.println(l1.val + " " + l1.next.val + " " + l1.next.next.val);
        //System.out.println(List.of(addTwoNumbers(l1, l2)));
    }
    static ListNode insert(int val, int index, ListNode prev) {
        if (index==0){
            ListNode node = new ListNode(val);
            node.next=prev;
            return node;
        }
        prev.next=insert(val, --index, prev.next);
        return prev;
    }
    static void removeDuplicates(ListNode node, ListNode curr){
        if (curr==null){
            return;
        }
        if (node.val==curr.val){
            node.next=curr.next;
        } else {
            node=node.next;
        }
        curr=curr.next;
        removeDuplicates(node, curr);
    }
    static ListNode mergeSortedLists(ListNode node1, ListNode node2){
        ListNode h,n;
        if (node1.val<=node2.val){
            h=new ListNode(node1.val);
            node1=node1.next;
        } else {
            h=new ListNode(node2.val);
            node2=node2.next;
        }
        n=h;
        while(node2!=null && node1!=null){
            if (node1.val<=node2.val){
                n.next=new ListNode(node1.val);
                node1=node1.next;
                n=n.next;
            } else {
                n.next=new ListNode(node2.val);
                node2=node2.next;
                n=n.next;
            }
        }
        while (node1!=null){
            n.next=new ListNode(node1.val);
            node1=node1.next;
            n=n.next;
        }
        while (node2!=null){
            n.next=new ListNode(node2.val);
            node2=node2.next;
            n=n.next;
        }
        return h;
    }
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode h1=new ListNode();ListNode h1b=new ListNode();
        ListNode h2b=new ListNode();ListNode h2;
        ListNode node1=l1;ListNode node2=l2;int carry=0;
        while(node1!=null && node2!=null){
            int s=addition(node1.val,node2.val);
            node1.val=s%10;
            if (carry==1){
                s=node1.val+1;
                if (s<10){
                    node1.val=s;
                }
            }
            if (s>9){
                carry=1;
            } else {
                carry=0;
            }
            h1=node1;
            node1=node1.next;
            node2=node2.next;
        }
        if (node1==null && node2==null && carry==1){
            ListNode j=new ListNode();
            h1.next=j;
            j.val=carry;
        } else if (node1!=null && node2==null){
            if (carry==1){
                while(node1!=null){
                    int s=addition(node1.val,carry);
                    node1.val=s%10;
                    if (s<=9){
                        carry=0;
                        break;
                    } else {
                        carry=1;
                    }
                    h1b=node1;
                    node1=node1.next;
                }
                if (carry==1){
                    ListNode j=new ListNode();
                    h1b.next=j;
                    j.val=1;
                }
            }
        } else if (node1==null && node2!=null){
            h2=node2;
            if (carry==1){
                while(node2!=null){
                    int s=addition(node2.val,carry);
                    node2.val=s%10;
                    if (s<=9){
                        carry=0;
                        break;
                    } else {
                        carry=1;
                    }
                    h2b=node2;
                    node2=node2.next;
                }
            }
            h1.next=h2;
            if (carry==1){
                ListNode j=new ListNode();
                h2b.next=j;
                j.val=1;
            }
        }
        return l1;
    }
    public static boolean hasCycle(ListNode head) {
        ListNode s=head;ListNode f=head;
        if (s==null || s.next==null){
            return false;
        }
        while (f.next != null){
            s=s.next;
            f=f.next.next;
            if (s==f){
                return true;
            }
            if (s==null || f==null){
                return false;
            }
        }
        return false;
    }
    static int lengthOfCycle(ListNode head){
        ListNode s=head;ListNode f=head;
        if (s==null || s.next==null){
            return 0;
        }
        while (f.next != null){
            s=s.next;
            f=f.next.next;
            if (s==f){
                int c=1;s=s.next;
                while(s!=f){
                    c++;
                    s=s.next;
                }
                return c;
            }
        }
        return 0;
    }
    static ListNode firstCycleNode(ListNode head){
        if (hasCycle(head)){
            int k=lengthOfCycle(head);ListNode s=head;ListNode f=head;
            while(k>0){
                s=s.next;
                k--;
            }
            while(s!=f){
                s=s.next;
                f=f.next;
            }
            return s;
        }
        return null;
    }
    static int addition(int x,int y){
        if (y==0){
            return x;
        }
        int carry=(x&y)<<1;
        return addition(x^y,carry);
    }
    static ListNode reverseList(ListNode head){
        if(head==null || head.next==null){
            return head;
        }
        ListNode node=null;
        ListNode curr=head;
        ListNode nx=curr.next;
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
    public static ListNode reverseBetween(ListNode head, int left, int right) {
        if (head==null || head.next==null || left==right){
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next=head;
        ListNode prev=dummy;
        for (int i=0;i<left-1;i++){
            prev=prev.next;
        }
        ListNode curr=prev.next;ListNode nx;
        for (int i=0;curr.next!=null && i<right-left;i++){
            nx=curr.next;
            curr.next=nx.next;
            nx.next=prev.next;
            prev.next=nx;
        }
        head=dummy.next;
        return head;
    }
    public void reorderList(ListNode head) {
        ListNode trueNode=head;ListNode temp;
        ListNode midNode=midNode(head);ListNode temp1;
        ListNode node=reverseList(midNode);
        while(trueNode!=null && node!=null){
            temp=trueNode.next;
            trueNode.next=node;
            trueNode=temp;
            temp1=node.next;
            node.next=trueNode;
            node=temp1;
        }
        // if (node!=null){
        //     trueNode.next=node;
        // }
    }
    static ListNode midNode(ListNode head){
        ListNode prev=null;
        ListNode s=head;
        ListNode f=head;
        while(f!=null && f.next!=null){
            prev=s;
            s=s.next;
            f=f.next.next;
        }
        prev.next=null;
        return s;
    }
    public static ListNode reverseKGroup(ListNode head, int k) {
        if (head.next==null){
            return head;
        }
        ListNode node=head,nx=null;int i=1,j=0,l=k;
        while(node!=null){
            j++;
            node=node.next;
        }
        while(i<j){
            head=reverseBetween(head,i,l);
            i+=k;
            l+=k;
        }
        return head;
    }
    public static void rearrange(ListNode head) {
        // add your code here
        ListNode s;
        ListNode f=head.next;
        ListNode node=new ListNode(f.val);
        ListNode head1=node;
        while(f!=null && f.next!=null){
            f=f.next.next;
            if (f!=null){
                node.next=new ListNode(f.val);
                node=node.next;
            }
        }
        node.next=null;
        f=head;s=f;
        while(f!=null && f.next!=null){
            f=f.next.next;
            s.next=f;
            if (f!=null){
                s=f;
            }
        }
        head1=reverseList(head1);
        s.next=head1;
    }
    public static ListNode rotateRight(ListNode head, int k) {
        if (head==null || head.next==null){
            return head;
        }
        ListNode prev,node=head;int l=0;
        while (node!=null){
            node=node.next;
            l++;
        }
        int h=0;k=(k<=l)?k:k%l;
        while(h<k){
            Pair<ListNode,ListNode> pair=lastElements(head);
            prev=pair.first();
            node=pair.second();
            node.next=head;
            head=node;
            prev.next=null;
            h++;
        }
        return head;
    }
    static Pair<ListNode,ListNode> lastElements(ListNode head){
        ListNode prev=null;ListNode node=head;
        while(node.next!=null){
            prev=node;
            node=node.next;
        }
        return new Pair<>(prev,node);
    }
    public record Pair<K, V>(K first, V second) {

    }

}

