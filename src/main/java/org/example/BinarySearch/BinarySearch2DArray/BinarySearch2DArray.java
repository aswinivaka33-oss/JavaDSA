package org.example.BinarySearch.BinarySearch2DArray;

import java.util.Arrays;

public class BinarySearch2DArray {
    public static void main(String[] args){
        int target=47;boolean u=false;
        int[][] matrix = {{1,3,5,7},{10,11,16,20},{23,30,34,50}};
        int cols=matrix[0].length;int rows=matrix.length;
        if (cols==1){
            int s=0;int e=rows-1;
            while(s<=e){
                int mid=s+(e-s)/2;
                if (matrix[mid][0]==target){
                    u=true;
                } else if(matrix[mid][0]>target){
                    e=mid-1;
                } else{
                    s=mid+1;
                }
            }
        }
        int[] arr = search(matrix,target);
        if (arr[0]!=-1){
            u=true;
        }
        System.out.println(u);
    }
static int[] binarySearch(int[][] arr,int target,int row, int start, int end){
    while(start<=end){
        int mid=start + (end-start)/2;
        if (arr[row][mid]==target){
            return new int[]{row,mid};
        }
        if (arr[row][mid]<target){
            start=mid+1;
        } else {
            end=mid-1;
        }
    }
    return new int[]{-1,-1};
}
static int[] search(int[][] arr, int target){
    int rows=arr.length;
    int cols=arr[0].length;
    int rStart=0;int rEnd=arr[0].length-1;int cMid=cols/2;
    if (rows==1){
        return binarySearch(arr,target,0,0,cols-1);
    }
    while(rStart<rEnd-1){
        int mid=rStart + (rEnd-rStart)/2;
        if (arr[mid][cMid]==target){
            return new int[]{mid,cMid};
        }
        if (arr[mid][cMid]<target){
            rStart=mid;
        } else {
            rEnd=mid;
        }
    }
    if (arr[rStart][cMid]==target){
        return new int[]{rStart,cMid};
    }
    if (cMid+1 < cols && arr[rEnd][cMid+1]==target){
        return new int[]{rStart,cMid+1};
    }
    if (cMid-1 >= 0 && arr[rStart][cMid-1]>=target){
        return binarySearch(arr,target,rStart,0,cMid-1);
    }
    if (cMid-1 >= 0 && arr[rEnd][cMid-1]>=target){
        return binarySearch(arr,target,rEnd,0,cMid-1);
    }
    if (cMid+1 < cols && arr[rStart][cMid+1]<=target){
        return binarySearch(arr,target,rStart,cMid+1,cols-1);
    } else if (cMid+1 < cols) {
        return binarySearch(arr,target,rEnd,cMid+1,cols-1);
    }
    return new int[]{-1,-1};
}
    }

