package org.example.BitManipulation;

public class BitManipulation {
    public static void main(String[] args) {
        bitManipulation(70,3);
    }
    static void bitManipulation(int num, int i) {
        // code here
        System.out.print(num & (1<<i-1));
        int s=num+(int)Math.pow(2,i);
        if ((num & (1<<i-1))==0) {
            System.out.print(s);
        } else {
            System.out.print(num);
        }
        s=num-(int)Math.pow(2,i);
        if ((num & (1<<i-1))==0){
            System.out.print(num);
        } else {
            System.out.print(s);
        }
    }
}
