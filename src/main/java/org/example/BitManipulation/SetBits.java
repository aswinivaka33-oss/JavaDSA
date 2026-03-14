package org.example.BitManipulation;

public class SetBits {
    public static void main(String[] args) {
        int n=99;
        System.out.println(setBits(n));
    }
    static int setBits(int n){
        int count=0;
        while(n>0){
            n-=(n&(-n));
            count++;
        }
        return count;
    }
}
