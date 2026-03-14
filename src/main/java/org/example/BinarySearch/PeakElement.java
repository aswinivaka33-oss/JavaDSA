package org.example.BinarySearch;

public class PeakElement {
    public static void main(String[] args){
        int[] arr = {1, 2, 3,4,5,6,7,8};
        System.out.println(peakElement(arr));
    }
//    public static int peakElement(int[] arr) {
//        // code here
//        int n=arr.length;int s=0;int e=n-1;
//        while(s<=e){
//            int m=s+(e-s)/2;
//            if ((m-1>=0 && arr[m]>arr[m-1]) && (m+1<n && arr[m]>arr[m+1])){
//                return arr[m];
//            } else if (m-1>=0 && arr[m-1]>arr[m]){
//                e=m-1;
//            } else {
//                s=m+1;
//            }
//        }
//        return -1;
//    }
    public static int peakElement(int[] arr) {
        // code here
        int s=0;int e=arr.length-1;
        while(s<=e){
            int m=s+(e-s)/2;
            if ((m-1>=0 && arr[m]>arr[m-1]) && (m+1<arr.length && arr[m]>arr[m+1])){
                return m;
            } else if (m-1>=0 && arr[m]<arr[m-1]){
                e=m-1;
            } else {
                s=m+1;
            }
        }
        if (arr[0]>arr[1]){
            return 0;
        }
        if (arr[arr.length-1]>arr[arr.length-2]){
            return arr[arr.length-1];
        }
        return -1;
    }
}
