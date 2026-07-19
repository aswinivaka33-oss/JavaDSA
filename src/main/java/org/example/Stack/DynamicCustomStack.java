package org.example.Stack;

public class DynamicCustomStack {
    private int[] data;
    public static final int DEFAULT_SIZE=5;
    private int ptr=-1;
    private int size=0;
    public DynamicCustomStack() {
        this.data=new int[DEFAULT_SIZE];
    }
    public int size(){
        return size;
    }
    public void insert(int ele) {
        if (ptr == data.length - 1){
            int[] data1 =new int[2*DEFAULT_SIZE];
            for (int i=0;i<size;i++){
                data1[i]=data[i];
            }
            data=data1;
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
