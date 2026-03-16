package org.example.Recursion;

import java.util.Arrays;

public class SelectionSortRecursion {
    public static void main(String[] args) {
        int[] arr=new int[]{2,3,5,6,1};
        selectionSort(arr,0,5);
        System.out.println(Arrays.toString(arr));
    }
    static void selectionSort(int[] arr, int c, int n){
         if (c==n){
             return;
         }
         int k=getMaxIndex(arr,n-1-c);
         if (k!=n-1-c){
             int temp=arr[k];
             arr[k]=arr[n-1-c];
             arr[n-1-c]=temp;
         }
         selectionSort(arr,c+1,n);
    }
    static int getMaxIndex(int[] arr, int j){
        int max=Integer.MIN_VALUE;int k = 0;
        for (int i=0;i<=j;i++){
            if (arr[i]>max){
                max=arr[i];
                k=i;
            }
        }
        return k;
    }
}
