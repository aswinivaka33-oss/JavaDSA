package org.example.Recursion;

public class BSInRotatedArray {
    public static void main(String[] args) {
        int[] arr = new int[]{10,20,30,40,5,9};
        System.out.println(binarySearchInRotatedArray(arr,100,0,5));
    }
    static int binarySearchInRotatedArray(int[] arr,int target,int s,int e){
        int m=s+(e-s)/2;
        if (arr[m]==target){
            return m;
        }
        if (s>e){
            return -1;
        }
        if (arr[m]>=arr[s]){
            if (target>=arr[s] && arr[m]>target){
                return binarySearchInRotatedArray(arr,target,s,m-1);
            } else {
                return binarySearchInRotatedArray(arr,target,m+1,e);
            }
        } else if (target>arr[m] && target <=arr[e]){
            return binarySearchInRotatedArray(arr,target,m+1,e);
        } else {
            return binarySearchInRotatedArray(arr,target,s,m-1);
        }
    }
}
