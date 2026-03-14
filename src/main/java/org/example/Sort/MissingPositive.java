package org.example.Sort;

public class MissingPositive {
    public static void main(String[] args) {
        int[] arr = {2,7,4,5,9,0,6,8,3};
        int k = firstMissingPositive(arr);
        System.out.println(k);
    }
    public static int firstMissingPositive(int[] nums) {
        int k=0;
        for (int i=0;i<nums.length;i++){
            if (nums[i]==1){
                k=i;break;
            }
        }
        if (nums[0]!=1 && k==0){
            return 1;
        }
        cyclicSort(nums,k);
        int o=1;
        for (int i=k;i<nums.length;i++){
            if (nums[k]==o){
                o++;
            } else {
                return o;
            }
        }
        return nums.length;
    }
    static void cyclicSort(int[] nums, int k){
        while(k<nums.length){
            // Swap only if the number is not in the correct spot
            if (nums[k]>0 && nums[k] != nums[nums[k]-1]) {
                swap(nums, k, nums[k]-1);
            } else {
                k++;
            }
        }
    }
    public static void swap(int[] arr,int start, int end){
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
    }
}
