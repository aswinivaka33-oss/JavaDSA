package org.example.BinarySearch;

public class RotatedArrayBinarySearch {
    public static void main(String[] args){
        int[] arr = {3, 5, 9, 14, 0, 1, 2};
        int highestEleAkaPivot = rbs(arr);
        System.out.println(highestEleAkaPivot);
    }
    static int rbs(int[] arr){
        int n=arr.length;
        int s=0,e=n-1;
        while(s<e){
            int m=s+(e-s)/2;
            if (arr[m]>arr[m+1]){
                return arr[m];
            } else if (arr[m]<arr[m-1]){
                return arr[m-1];
            } else if (arr[m]<=arr[s]){
                e=m-1;
            } else {
                s=m+1;
            }
        }
        return s;
    }
}
