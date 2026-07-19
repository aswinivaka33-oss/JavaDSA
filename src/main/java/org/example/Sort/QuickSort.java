package org.example.Sort;

import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int[] arr = {9,2,6,9,1,4,4,3};
        quickSort(arr,0,7);
        System.out.println(Arrays.toString(arr));
    }
    static void quickSort(int[] arr, int low, int high){
        if (low>=high){
            return;
        }
        int s=low;
        int e=high;
        int m=s+(e-s)/2;
        int pivot=arr[m];
        while(s<=e){
            while(arr[s]<pivot){
                s++;
            }
            while(arr[e]>pivot){
                e--;
            }
            if (s<=e){
                CyclicSort.swap(arr, s, e);
                s++;e--;
            }
        }
        quickSort(arr,low,e);
        quickSort(arr,s,high);
    }
}
