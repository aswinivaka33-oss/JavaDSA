package org.example.BinarySearch;

import java.util.Arrays;

public class FindPeakElement {
    public static void main(String[] args){
        int[] arr = {9,7,3,7,8,10};
        int highestEleAkaPivot = findPeakElement(arr);
        System.out.println(highestEleAkaPivot);
    }
    public static int findPeakElement(int[] nums) {
        int n=nums.length;
        if (n==1){
            return 0;
        }
        if (n==2){
            return (nums[0]>nums[1])?0:1;
        }
        Arrays.sort(nums);
        int s=0;int e=n-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if ((mid-1>=0 && nums[mid]>nums[mid-1]) && (mid+1<n && nums[mid]>nums[mid+1])){
                return mid;
            } else if ((mid-1>=0 && nums[mid]>nums[mid-1]) && (mid+1<n && nums[mid]<=nums[mid+1])){
                s=mid+1;
            } else {
                e=mid-1;
            }
        }
        return s;
    }
}
