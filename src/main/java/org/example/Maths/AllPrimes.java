package org.example.Maths;

public class AllPrimes {
    public static void main(String[] args) {
        System.out.println(countPrimes(50));
    }
    public static int countPrimes(int n) {
        if (n<=1){
            return 0;
        }
        int c=2;
        for (int i=4;i<n;i++){
            int j;
            for (j=2;j*j<=i;j++){
                if (i%j==0){
                    break;
                }
            }
            if (i%j!=0 && j*j>i){
                c++;
            }
        }
        return c;
    }
}
