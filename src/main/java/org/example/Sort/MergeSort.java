package org.example.Sort;

import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = new int[]{8,4,3,12,6,5};
        int[] nums1=new int[]{1,2,3,0,0,0};
        int[] nums2=new int[]{2,5,7};
     //   merge(nums1,3,nums2,3);
        mergeSortInPlace(arr,0,6);
        System.out.println(Arrays.toString(arr));
       // System.out.println(Arrays.toString(mergeSort(arr)));
    }
    static int[] mergeSort(int[] arr){
        if (arr.length==1){
            return arr;
        }
        int mid=arr.length/2;
        int[] left = mergeSort(Arrays.copyOfRange(arr,0,mid));
        int[] right = mergeSort(Arrays.copyOfRange(arr,mid,arr.length));
        return merge(left,right);
    }
    static int[] merge(int[] first, int[] second){
        int[] mix = new int[first.length+second.length];
        int i=0,j=0,k=0;
        while(i<first.length && j<second.length){
            if (first[i]<second[j]){
                mix[k]=first[i];
                i++;
                k++;
            } else {
                mix[k]=second[j];
                j++;
                k++;
            }
        }
        while(i<first.length){
            mix[k]=first[i];
            i++;k++;
        }
        while(j<second.length){
            mix[k]=second[j];
            j++;k++;
        }
        return mix;
    }
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        if (n>0){
            int i=0,j=0;int h=m;
            while(i<nums1.length && j<n){
                if (nums1[i]<nums2[j]){
                    i++;
                } else {
                    h+=1;
                    int temp=nums1[i];
                    nums1[i]=nums2[j];
                    for (int l=i+1;l<h;l++){
                        int t=nums1[l];
                        nums1[l]=temp;
                        temp=t;
                    }
                    j++;i++;
                }
            }
            while(h<nums1.length){
                nums1[h]=nums2[j];
                j++;h++;
            }
        }
    }
    public static void mergeSortInPlace(int[] arr, int s,int e){
        if (e-s==1){
            return;
        }
        int mid=(s+e)/2;
        mergeSortInPlace(arr,0,mid);
        mergeSortInPlace(arr,mid,e);
        mergeInPlace(arr,s,mid,e);
    }
    static void mergeInPlace(int[] arr, int s, int m, int e){
        int[] mix=new int[e-s];
        int i=s;int j=m;int k=0;
        while(i<m && j<e){
            if (arr[i]<arr[j]){
                mix[k]=arr[i];i++;k++;
            } else {
                mix[k]=arr[j];j++;k++;
            }
        }
        while(i<m){
            mix[k]=arr[i];
            i++;k++;
        }
        while(j<e){
            mix[k]=arr[j];
            j++;k++;
        }
        System.arraycopy(mix,0,arr,s,e-s);
    }
}
