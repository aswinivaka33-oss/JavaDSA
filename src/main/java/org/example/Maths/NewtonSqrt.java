package org.example.Maths;

public class NewtonSqrt {
    public static void main(String[] args) {
        System.out.println(newtonSqrt(40));
    }
    static double newtonSqrt(double n){
        double x=n;double root=0;
        while(true){
            root = 0.5 * (x + (n/x));
            if (Math.abs(root-x)<0.5){
                break;
            }
            x=root;
        }
        return root;
    }
}
