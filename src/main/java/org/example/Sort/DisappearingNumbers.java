package org.example.Sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DisappearingNumbers {
    public static void main(String[] args) {
        int[] arr = {4,3,2,7,8,2,3,1};
        System.out.println(findDisappearedNumbers(arr));
    }
    public static List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> als = new ArrayList<>();
        for (int i=0;i<nums.length;i++){
            if (nums[i]!=i+1){
                cyclicSort(nums);
            }
        }
        for (int i=0;i<nums.length;i++){
            if (nums[i]!=i+1){
                als.add(i+1);
            }
        }
        return als;
    }
    static void cyclicSort(int[] nums){
        for (int j=0;j<nums.length;j++){
            if (nums[j]==j+1){
                continue;
            } else {
                swap(nums,j,nums[j]-1);
            }
        }
    }
    public static void swap(int[] arr,int start, int end){
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
    }
}
