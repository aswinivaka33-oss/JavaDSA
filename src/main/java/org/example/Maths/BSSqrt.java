package org.example.Maths;

public class BSSqrt {
    public static void main(String[] args) {
        System.out.println(mySqrt(5000000));
    }
    public static int mySqrt(int x) {
        int s=1,e=x;int m=0;
        while(s<=e){
            m=s+(e-s)/2;
            if (m*m==x){
                return m;
            } else if (m*m>x){
                e=m-1;
            } else if (m*m<x){
                s=m+1;
            }
        }
        return (m*m>x)?m-1:m;
    }
}
