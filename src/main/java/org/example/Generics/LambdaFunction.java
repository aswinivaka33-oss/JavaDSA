package org.example.Generics;

public class LambdaFunction {

    public static void main(String[] args) {
        Operation sum = (a, b)->a+b;
        Operation prod = (a,b)->a*b;
        Operation sub = (a,b)->a-b;
        Operation div = (a,b)->a/b;

        int mysum=LambdaFunction.op(sum,2,3);
        int myprod=LambdaFunction.op(prod,4,5);
        int mySub=LambdaFunction.op(sub,6,4);
        System.out.println(mysum);
        System.out.println(myprod);
        System.out.println(mySub);
    }
    static int op(Operation k, int a, int b){
        return k.operation(a,b);
    }
}
