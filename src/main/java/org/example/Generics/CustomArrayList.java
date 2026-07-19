package org.example.Generics;

import java.util.Arrays;

public class CustomArrayList {
    private int[] data;
    private int size=0;
    public int DEFAULT_SIZE=10;
    public CustomArrayList(){
        this.data=new int[DEFAULT_SIZE];
    }
    public void add(int num){
        if (isFull(data)){
            resize();
        }
        data[size++]=num;
    }
    private boolean isFull(int[] data){
        return data.length==DEFAULT_SIZE;
    }
    private void resize(){
        int[] temp=new int[2 * DEFAULT_SIZE];
        System.arraycopy(data, 0, temp, 0, data.length);
        data=temp;
    }
    public void remove(){
        data[size--]=0;
    }
    public void insert(int index, int num){
        data[index]=num;
    }
    public int size(){
        return size;
    }

    @Override
    public String toString() {
        return "CustomArrayList{" +
                "data=" + Arrays.toString(data) +
                ", size=" + size +
                '}';
    }

    public static void main(String[] args) {
        CustomArrayList cs = new CustomArrayList();
        for (int i=0;i<15;i++){
            cs.add(i*10);
        }
        cs.remove();
        System.out.println(cs);
    }
}
