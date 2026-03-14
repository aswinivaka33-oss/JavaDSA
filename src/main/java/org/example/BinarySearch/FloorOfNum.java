package org.example.BinarySearch;

public class FloorOfNum {
    public static void main(String[] args){
        int[] arr = {2, 3, 5, 9, 14, 16, 18};
        int target=1;
        int res = floorOfNum(arr, target);
        System.out.println(res);
    }
    public static int floorOfNum(int[] arr, int target){
        int s=0;
        int e=arr.length-1;
        if (target > arr[e]){
            return -1;
        }
        if (target < arr[s]){
            return arr[s];
        }
        while(s<=e){
            int mid=s+(e-s)/2;
            if (arr[mid]<target){
                s=mid+1;
            } else if(arr[mid]>target){
                e=mid-1;
            } else {
                return arr[mid];
            }
        }
        return arr[e];
    }
}
