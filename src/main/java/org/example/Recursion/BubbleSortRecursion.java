package org.example.Recursion;

import java.util.Arrays;

public class BubbleSortRecursion {
    public static void main(String[] args) {
        int[][] arr = new int[][]{{10,20,30},
                {45,23,90},
                {76,45,21}};
        bubbleSort(arr,0,0);
        System.out.println(Arrays.deepToString(arr));
    }
    static void bubbleSort(int[][] arr,int row,int col){
        if (row==arr.length){
            return;
        }
        if (arr[row].length-1==col){
            bubbleSort(arr,++row,0);
        }
        if (arr.length>row && col<arr[row].length-1){
            if (arr[row][col]>arr[row][col+1]){
                int temp=arr[row][col];
                arr[row][col]=arr[row][col+1];
                arr[row][col+1]=temp;
            }
            bubbleSort(arr,row,++col);
        }
    }
}
