package org.example.BinarySearch;

import java.util.Arrays;

public class FirstAndLastIndex {
    public static void main(String[] args){
        int[] nums = {5,7,7,8,8,10};
        int target=8;
        System.out.println(Arrays.toString(searchRange(nums, target)));
    }
    public static int[] searchRange(int[] nums, int target) {
        int s=0;
        int e=nums.length-1;
        int i=0,j=0,k=0;
        int[] arr = {-1,-1};
        while(s<=e){
            int m=s+(e-s)/2;
            if (nums[m]==target){
                i=m;;k++;
                s=m+1;
            } else if (nums[m]>target){
                e=m-1;
            } else {
                s=m+1;
            }
        }
        s=0;e=nums.length-1;
        while(s<=e){
            int m=s+(e-s)/2;
            if (nums[m]==target){
                j=m;k++;
                e=m-1;
            } else if (nums[m]>target){
                e=m-1;
            } else {
                s=m+1;
            }
        }
        if (k > 0){
            arr[0]=j;arr[1]=i;
            return arr;
        }
        return arr;
    }
}
