package org.example.Sort;

import java.util.Arrays;

public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {2,7,4,5,9,0,6,8,3};
        int k = missingNumber(arr);
        System.out.println(k);
    }
    public static int missingNumber(int[] nums) {
        for (int i=0;i<nums.length;i++){
            if (nums[i]!=i && nums[i]!=-1){
                cyclicSort(nums);
            }
        }
        for (int i=0;i<nums.length;i++){
            if (nums[i]!=i){
                return i;
            }
        }
        return nums.length;
    }
    static void cyclicSort(int[] nums){
        int j=0;int n=nums.length;
        while(j<n){
            if (nums[j]==n){
                nums[j]=-1;
            } else if (nums[j]==-1 || nums[j]==j){
                j++;continue;
            } else if (nums[j]!=j && nums[nums[j]]==-1){
                nums[nums[j]]=nums[j];
                nums[j]=-1;
            } else if (nums[j]!=j && nums[j]<n){
                int temp=nums[j];
                nums[j]=nums[nums[j]];
                nums[temp]=temp;
            }
            j++;
        }
    }
}
