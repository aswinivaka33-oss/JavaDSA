package org.example.BitManipulation;

public class PowerOfTwo {
    public static void main(String[] args) {
        System.out.println(powerOfTwo(16));
    }
    static boolean powerOfTwo(int x){
        return (x & (x-1))==0;
    }
}
