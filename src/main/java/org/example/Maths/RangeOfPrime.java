package org.example.Maths;

public class RangeOfPrime {
    public static void main(String[] args) {
        int n=40;
        boolean[] primes = new boolean[n+1];
        rangeOfPrime(n,primes);
    }
    static void rangeOfPrime(int n, boolean[] primes){
        for (int i=2;i<n;i++){
            if (!primes[i]){
                for (int j=i*2;j<n;j+=i){
                    primes[j]=true;
                }
            }
        }
        for (int i=2;i<n;i++){
            if (!primes[i]){
                System.out.print(i + " ");
            }
        }
    }
}

