package org.example.Sort;

import java.util.Arrays;

public class CyclicSort {
    public static void main(String[] args) {
        int[] arr = {6,3,5,7,2,8,1,4};
        for (int j=0;j<arr.length;j++){
            if (arr[j]!=j+1){
                cyclicSort(arr);
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void swap(int[] arr,int start, int end){
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
    }
    public static void cyclicSort(int[] arr){
        int i=0;
        while(i<arr.length) {
            if (arr[i] != i+1) {
                swap(arr, i, arr[i] - 1);
            } else {
                i++;
            }
        }
    }
}
