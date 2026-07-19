package org.example.Stack;

public class CustomStack {
    private final int[] data;
    public static final int DEFAULT_SIZE=5;
    private int ptr=-1;
    private int size=0;
    public CustomStack() {
        this.data=new int[DEFAULT_SIZE];
    }
    public int size(){
        return size;
    }
    public void insert(int ele) {
        if (ptr == data.length - 1){
            throw new IndexOutOfBoundsException("Stack is full");
        }
        data[++ptr]=ele;
        size++;
    }
    public void remove() {
        if (ptr<0){
            throw new IndexOutOfBoundsException();
        }
        data[ptr--]=0;
        size--;
    }
    public void display(){
        for (int i=ptr;i>=0;i--){
            System.out.print(data[i] + " <- ");
        }
        System.out.print("END");
    }
}
