package org.example.Recursion;

public class PatternRecursion {
    public static void main(String[] args) {
        patternPrint(5,0);
    }
    static void patternPrint(int r, int c){
        if (r==0){
            return;
        }
        if (c<r){
            patternPrint(r,++c);
            System.out.print("*" + " ");
        } else {
            patternPrint(--r,0);
            System.out.println();
        }
    }
    static void patternPrint1(int r, int c){
        if (r==0){
            return;
        }
        if (c<r){
            System.out.print("*" + " ");
            patternPrint1(r,++c);
        } else {
            System.out.println();
            patternPrint1(--r,0);
        }
    }
//    static int minSum(int[][] arr, int r, int c){
//        if ()
//    }
}
