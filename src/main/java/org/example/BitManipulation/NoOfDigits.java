package org.example.BitManipulation;

public class NoOfDigits {
    public static void main(String[] args) {
        System.out.println(noOfDigits(14,2));
    }
    static int noOfDigits(int n, int b){
        return (int)(Math.log(n)/Math.log(b))+1;
    }
}
