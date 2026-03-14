package org.example.Pattern;

public class Patterns {
    public static void main(String[] args) {
//        pattern(5);
//        pattern1(5);
//        pattern2(5);
//        pattern3(5);
//        pattern4(5);
//        pattern5(5);
        square(10);double j = (double)5/8;
        System.out.println(j*10);
    }

    public static void pattern(int x) {
        for (int i = 1; i <= x; i++) {
            for (int j = x - i; j >= 0; j--) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pattern1(int x) {
        for (int i = 1; i <= x; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pattern2(int x) {
        for (int i = 1; i <= x; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void pattern3(int x) {
        for (int i = 1; i <= 2 * x; i++) {
            int c = (i > x) ? 2 * x - i : i;
            for (int j = 1; j <= c; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void pattern4(int x) {
        for (int i = 1; i <= 2 * x; i++) {
            for (int s=0;s<x-i;s++){
                System.out.print(" ");
            }
            int c = (i > x) ? 2 * x - i : i;
            for (int j = 1; j <= c; j++) {
                System.out.print("* ");
            }
            for (int s=0;s<x-i-1;s++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void pattern5(int x) {
        int n=x;x=2*x;
        for (int i = 0; i <= x; i++) {
            for (int j = 0; j <= x; j++) {
                int min = n-Math.min(Math.min(i,j),Math.min(x-i,x-j));
                System.out.print(min);
            }
            System.out.println();
        }
    }
    public static void square(int s) {
        for (int i=0;i<s;i++){
            for (int j=0;j<s;j++){
                if ((i>0 && i<s-1 && (j==0 || j==s-1)) || (i==0 || i==s-1)){
                    System.out.print("*" + " ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println("");
        }
    }
}
