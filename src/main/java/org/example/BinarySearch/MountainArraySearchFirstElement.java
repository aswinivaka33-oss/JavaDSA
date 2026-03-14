package org.example.BinarySearch;

public class MountainArraySearchFirstElement {
    public static void main(String[] args){
        int[] arr = {2,3,4,5,6,8,7,3,1};
        int target = 1;
        System.out.println(findInMountainArray(target,arr));
    }
    public static int findInMountainArray(int target, int[] mountainArr) {
        int s=0;int n=mountainArr.length;
        int e=n-1;
        int y=-1;
        while(s<=e){
            int m=s+(e-s)/2;
            if (mountainArr[m]>target && (m+1 < n && mountainArr[m+1]>target)){
                e=m-1;
            } else if (mountainArr[m]<target || (mountainArr[m]>target && mountainArr[m+1]<=target)){
                s=m+1;
            } else if (mountainArr[m]==target && (m+1 < n && mountainArr[m+1]>target)){
                return m;
            } else {
                y=m;
                e=m-1;
            }
        }
        return y;
    }
}
