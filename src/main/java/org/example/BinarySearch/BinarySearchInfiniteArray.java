package org.example.BinarySearch;

public class BinarySearchInfiniteArray {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int target = 9;
        System.out.println(ans(arr,target));
    }
    public static int ans(int[] arr, int target){
        int start=0;int end=1;
        while(arr[end]<target){
            int temp = end+1;
            if (end + (end - start + 1) * 2 < arr.length){
                end = end + (end - start + 1) * 2;
            } else {
                end = arr.length-1;
            }
            start = temp;
        }
        return binarySearch(arr,target,start,end);
    }
    public static int binarySearch(int[] arr, int target,int start,int end){
        while(start<=end){
            int m=start+(end-start)/2;
            if (arr[m]==target){
                return m;
            } else if(arr[m]>target){
                end=m-1;
            } else {
                start=m+1;
            }
        }
        return -1;
    }
}
