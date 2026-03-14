package org.example.Maths;

public class SumOfAlternateDigits {
    public static void main(String[] args) {
        System.out.println(alternateDigitSum(521));
    }
    public static int alternateDigitSum(int n) {
        int k=(int)Math.log10(n)+1;int sum=0;
        for (int i=k-1;i>=0;i--){
            if(i+1%2==0){
                sum-=n%10;
            }else {
                sum+=n%10;
            }
            n/=10;
        }
        return sum;
    }
}
