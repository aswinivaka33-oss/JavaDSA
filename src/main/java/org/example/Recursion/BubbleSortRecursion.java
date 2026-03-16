package org.example.Recursion;

import java.util.Arrays;

public class BubbleSortRecursion {
    public static void main(String[] args) {
        int[][] nums = new int[][]{{10,9,2},
                {34,78,43},
                {12,31,10}};
        int[] arr = new int[]{4,3,2,1};
        bubbleSort1DArray(arr,0,0);
        bubbleSort2DArray(nums,0,0,0);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.deepToString(nums));
    }
    static void bubbleSort2DArray(int[][] arr,int row, int r, int c){
        if (row==arr.length){
            return;
        }
        if (c<arr[row].length-1){
            if (arr[row][c]>arr[row][c+1]){
                int temp = arr[row][c];
                arr[row][c]=arr[row][c+1];
                arr[row][c+1]=temp;
            }
            bubbleSort2DArray(arr,row,r,c+1);
        } else {
            if (r==arr.length-1){
                bubbleSort2DArray(arr,row+1,0,0);
            } else {
                bubbleSort2DArray(arr,row,r+1,0);
            }
        }
    }
    static void bubbleSort1DArray(int[] arr, int r, int c) {
        if (r == arr.length) {
            return;
        }
        if (c<arr.length-1) {
            if (arr[c] > arr[c + 1]) {
                int temp = arr[c];
                arr[c] = arr[c + 1];
                arr[c + 1] = temp;
            }
            bubbleSort1DArray(arr,r,c+1);
        } else {
            bubbleSort1DArray(arr,r+1,0);
        }
    }
}
