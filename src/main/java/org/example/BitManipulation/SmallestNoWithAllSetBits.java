package org.example.BitManipulation;

public class SmallestNoWithAllSetBits {
    public static void main(String[] args) {
        System.out.println(smallestNumber(5));
    }
    public static int smallestNumber(int n) {
        while(n>0){
            if ((n & 1)==0){
                n=n+1;
            } else {
                n=n>>1;
            }
        }
        return n;
    }
}
