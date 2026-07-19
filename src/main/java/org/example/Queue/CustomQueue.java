package org.example.Queue;

public class CustomQueue {
    private final int[] data;
    public static final int DEFAULT_SIZE=5;
    private int end=0;
    private int size=0;
    public CustomQueue(){
        this.data=new int[DEFAULT_SIZE];
    }
    public int size(){
        return size;
    }
    public void insert(int ele){
        if (end == data.length){
            throw new IndexOutOfBoundsException("Queue is full");
        }
        data[end++]=ele;
        size++;
    }
    public void remove() {
        if (size==0){
            throw new IndexOutOfBoundsException("Queue is empty");
        }
        for (int i=1;i<size;i++){
            data[i-1]=data[i];
        }
        size--;
    }
    public void display(){
        for (int i=0;i<size;i++){
            System.out.print(data[i] + " -> ");
        }
        System.out.print("END");
    }
}
