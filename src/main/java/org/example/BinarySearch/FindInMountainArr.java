package org.example.BinarySearch;

public class FindInMountainArr {
    public static void main(String[] args){
        int[] arr = {0,5,3,1};
        int target=1;
        System.out.println(findInMountainArray(target,arr));
    }
    public static int findInMountainArray(int target, int[] mountainArr) {
        int peak = peakElement(mountainArr);
        int firstTry = binarySearch(mountainArr,target,0,peak);
        if (firstTry!=-1){
            return firstTry;
        } else {
            return binarySearchDsc(mountainArr,target,peak,mountainArr.length-1);
        }
    }
    static int peakElement(int[] mountainArr){
        int s=0;int e=mountainArr.length-1;
        while(s<e){
            int m=s+(e-s)/2;
            if (mountainArr[m]>mountainArr[m+1]){
                e=m-1;
            } else {
                s=m+1;
            }
        }
        return s;
    }
    static int binarySearch(int[] mountainArr, int target,int start,int end){
        while(start<=end){
            int mid=start+(end-start)/2;
            int k=mountainArr[mid];
            if(k==target){
                return mid;
            } else if (k>target){
                end=mid-1;
            } else {
                start=mid+1;
            }
        }
        return -1;
    }
    static int binarySearchDsc(int[] mountainArr, int target, int start, int end){
        while(start<=end){
            int mid=start+(end-start)/2;
            int k=mountainArr[mid];
            if(k==target){
                return mid;
            } else if (k>target){
                start=mid+1;
            } else {
                end=mid-1;
            }
        }
        return -1;
    }
}
