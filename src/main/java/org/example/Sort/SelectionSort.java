package org.example.Sort;

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {2,3,1,4,5};
        System.out.println(Arrays.toString(selectionSort(arr)));
    }

    public static int getMaxIndex(int[] arr,int start, int end){
        int max=Integer.MIN_VALUE;int j=0;
        for (int i=start;i<=end;i++){
            if (max<arr[i]){
                max=arr[i];
                j=i;
            }
        }
        return j;
    }
    public static int[] selectionSort(int[] arr){
        int n=arr.length;
        for (int i=0;i<n;i++){
            int k=getMaxIndex(arr,0,n-i-1);
            int temp=arr[n-i-1];
            arr[n-i-1]=arr[k];
            arr[k]=temp;
        }
        return arr;
    }
}
