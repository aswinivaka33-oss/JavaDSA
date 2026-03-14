package org.example.Recursion;

import java.util.ArrayList;
import java.util.Arrays;

public class RecursionInArray {
    public static void main(String[] args) {
        int[] arr = new int[]{10,30,10,20,10,10,40};
        ArrayList<Integer> al = new ArrayList<>();
//        System.out.println(isSortedArray(arr,0));
//        System.out.println(isTargetPresent(arr,20,0));
        System.out.println(allIndexesOfTarget(arr,10,0));
    }
    static boolean isSortedArray(int[] arr, int i){
        if (i==arr.length-1){
            return true;
        }
        if (arr[i]>arr[i+1]){
            return false;
        }
        return isSortedArray(arr,i+1);
    }
    static boolean isTargetPresent(int[] arr, int target, int i){
        if (arr[i]==target){
            return true;
        }
        if (i==arr.length-1){
            return false;
        }
        return isTargetPresent(arr,target,i+1);
    }
    //index of the Target
    static int indexOfTarget(int[] arr, int target, int i){
        if (arr[i]==target){
            return i;
        }
        if (i==arr.length-1){
            return -1;
        }
        return indexOfTarget(arr,target,i+1);
    }
    //all indexes of the target
    static ArrayList<Integer> indexesOfTarget(int[] arr, int target, int i, ArrayList<Integer> al){
        if (arr[i]==target){
            al.add(i);
        }
        if (i==arr.length-1){
            return al;
        }
        return indexesOfTarget(arr,target,i+1,al);
    }
    //first and last element of the target
    static ArrayList<Integer> firstAndLastIndexesOfTarget(int[] arr, int target, int i, ArrayList<Integer> al){
        if (arr[i]==target){
            al.add(i);
        }
        if (arr[arr.length-i-1]==target){
            al.add(arr.length-i-1);
        }
        if (al.size()==2){
            return al;
        }
        if (i==arr.length-1){
            return al;
        }
        return firstAndLastIndexesOfTarget(arr,target,i+1,al);
    }
    //getting indexes list of a target element without ArrayList argument in function
    static ArrayList<Integer> allIndexesOfTarget(int[] arr, int target, int i){
        ArrayList<Integer> al = new ArrayList<>();
        if (i==arr.length){
            return al;
        }
        if (arr[i]==target){
            al.add(i);
        }
        ArrayList<Integer> beforeFunctionArrayList = allIndexesOfTarget(arr,target,i+1);
        al.addAll(beforeFunctionArrayList);
        return al;
    }
    //getting indexes list of a target element without ArrayList argument in function method 2
    static ArrayList<Integer> allIndexesOfTarget1(int[] arr, int target, int i){
        boolean hasSomeValue=false;
        if (i==arr.length){
            return new ArrayList<>();
        }
        if (arr[i]==target){
            hasSomeValue=true;
        }
        ArrayList<Integer> beforeFunctionArrayList = allIndexesOfTarget1(arr,target,i+1);
        if (hasSomeValue){
            beforeFunctionArrayList.add(i);
        }
        return beforeFunctionArrayList;
    }
}
