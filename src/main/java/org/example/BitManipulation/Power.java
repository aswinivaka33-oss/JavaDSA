package org.example.BitManipulation;

public class Power {
    public static void main(String[] args) {
        System.out.println(power(2,3));
    }
    static int power(int a, int b){
        int base=a,pow=b;int ans=1;
        while(pow>0){
            if ((pow&1)==1){
                ans*=base;
            }
            base*=base;
            pow=(pow>>1);
        }
        return ans;
    }
}
