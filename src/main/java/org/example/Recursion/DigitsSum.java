package org.example.Recursion;

public class DigitsSum {
    public static void main(String[] args) {
//        System.out.println(sum1(13756));
//        System.out.println(prod(123450));

//        reverse(n);
        int n=10090008;
//        n=reverse2(n);
//        System.out.println(n);
//        System.out.println(palindrome1(n));
        System.out.println(countZeroes(n));
    }
    //sum of the digits
    static int sum1(int n){
        if (n/10==0){
            return n%10;
        }
        return n%10 + sum1(n/10);
    }
    //product of the digits
    static int prod(int n){
        if (n/10==0){
            return n%10;
        }
        return n%10 * sum1(n/10);
    }
    //First reverse function way by using a variable
    public static int sum=0;
    static void reverse(int n){
        if (n==0){
            return;
        }
        sum=sum*10 + n%10;
        reverse(n/10);
    }
    //Second reverse function way with no of digits
    static int reverse2(int n){
        int digits = (int)Math.log10(n);
        return helper(n,digits);
    }
    //helper recursion function for reversing the number
    static int helper(int n, int args){
        if (n/10==0){
            return n%10;
        }
        return (n%10)*((int)Math.pow(10,args)) + helper(n/10,args-1);
    }
    //Palindrome
    static boolean palindrome(int n){
        if (n==reverse2(n)){
            return true;
        }
        return false;
    }
    //Second way of palindrome
    static boolean palindrome1(int n){
        int k=(int)Math.log10(n);
        return palindromeHelper(n,k);
    }
    static boolean palindromeHelper(int n, int k){
        if (n/10==0){
            return true;
        }
        return n%10==n/((int)Math.pow(10,k)) && palindromeHelper(n/10-((n/(int)Math.pow(10,k))*(int)Math.pow(10,k-1)),k-2);
    }
    //Count zeroes in number
    static int count=0;
    static int countZeroes(int n){
        if (n==0){
            return count;
        }
        if (n%10==0){
            count++;
        }
        return countZeroes(n/10);
    }
}
