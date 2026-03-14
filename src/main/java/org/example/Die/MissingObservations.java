package org.example.Die;

import java.util.Arrays;

public class MissingObservations {
    public static void main(String[] args) {
        int[] arr = {4,5,6,2,3,6,5,4,6,4,5,1,6,3,1,4,5,5,3,2,3,5,3,2,1,5,4,3,5,1,5};
        System.out.println(Arrays.toString(missingRolls(arr, 4, 40)));
    }
    public static int[] missingRolls(int[] rolls, int mean, int n) {
        int s=0;
        for (int i=0;i<rolls.length;i++){
            s+=rolls[i];
        }
        int k=((rolls.length+n)*mean)-s;
        if (k>6*n){
            return new int[]{};
        } else if (k==n){
            int[] arr = new int[n];
            Arrays.fill(arr, 1);
            return arr;
        } else if (k==2*n){
            int[] arr = new int[n];
            Arrays.fill(arr, 2);
            return arr;
        } else if (k==3*n){
            int[] arr = new int[n];
            Arrays.fill(arr, 3);
            return arr;
        } else if (k==5*n){
            int[] arr = new int[n];
            Arrays.fill(arr, 5);
            return arr;
        } else if (k==4*n){
            int[] arr = new int[n];
            Arrays.fill(arr, 4);
            return arr;
        } else if (k==6*n){
            int[] arr = new int[n];
            Arrays.fill(arr, 6);
            return arr;
        } else {
            int[] arr = new int[n];
            if (k/2==n && k%2==1){
                for (int i=0;i<n-1;i++){
                    arr[i]=2;
                }
                arr[n-1]=3;
                return arr;
            } else if (k/3==n && k%3==1){
                for (int i=0;i<n-1;i++){
                    arr[i]=3;
                }
                arr[n-1]=4;
                return arr;
            } else if (k/4==n && k%4==1){
                for (int i=0;i<n-1;i++){
                    arr[i]=4;
                }
                arr[n-1]=5;
                return arr;
            } else if (k/5==n && k%5==1){
                for (int i=0;i<n-1;i++){
                    arr[i]=5;
                }
                arr[n-1]=6;
                return arr;
            } else {
                int i=1;
                while(i<=4){
                    if (k/i==n && i+(k%i)<=6){
                        for (int l=0;l<n-1;l++){
                            arr[l]=i;
                        }
                        arr[n-1]=i+(k%i);return arr;
                    } else {

                    }
                    i++;
                }
            }
            return new int[]{};
        }
    }
}
