package org.example.Recursion;

public class BasicRecursion {
    public static void main(String[] args) {
    //    rangeElements(5);
        rangeElements2(5);
        System.out.println(sum(5));
    }
    static void rangeElements(int n){
        if (n==0){
            return;
        }
        System.out.println(n);
        rangeElements(n-1);
    }
    static void rangeElements1(int n){
        if (n==0){
            return;
        }
        rangeElements1(n-1);
        System.out.println(n);
    }
    static int sum(int n){
        if (n<=1){
            return 1;
        }
        return n + sum(n-1);
    }
    static void rangeElements2(int n){
        if (n==0){
            return;
        }
        System.out.println(n);
        rangeElements2(--n);//--n first passes n-1 value whereas n-- first passes n then subtracts 1
    }
}
