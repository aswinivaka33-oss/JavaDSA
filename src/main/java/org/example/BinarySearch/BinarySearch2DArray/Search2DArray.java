package org.example.BinarySearch.BinarySearch2DArray;

import java.util.Arrays;

public class Search2DArray {
    public static void main(String[] args){
        int target=39;
        int[][] matrix = {
                {10,20,30,40},
                {15,25,35,45},
                {28,29,39,47},
                {33,34,40,50}
        };
        int[] res=search(matrix,target);
        System.out.println(Arrays.toString(res));

    }
    static int[] search(int[][] arr, int target){
        int r=0;int c=arr.length-1;
        while(r<arr.length && c>=0){
            if (arr[r][c]==target){
                return new int[]{r,c};
            }
            if (arr[r][c]<target){
                r++;
            } else {
                c--;
            }
        }
        return new int[]{-1,-1};
    }
}
