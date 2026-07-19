package org.example.BoyerMoore;

import java.util.Arrays;

public class MajorityElement {
    public static void main(String[] args) {
        int[] arr = {2, 2, 2, 2, 2, 3, 4, 5, 1};
        System.out.println(majorityElement(arr));
    }

    static int majorityElement(int arr[]) {
        // code here
        int n = arr.length;
        if (n == 1) {
            return arr[0];
        }
        if (n == 2) {
            return (arr[0] == arr[1]) ? arr[0] : -1;
        }
        int count = 0;
        int candidate = -1;
        for (int ele : arr) {
            if (count == 0) {
                candidate = ele;
            }
            count += (ele == candidate) ? 1 : -1;
        }
        count = 0;
        for (int ele : arr) {
            if (ele == candidate) {
                count++;
            }
        }
        if (count > n / 2) {
            return candidate;
        }
        return -1;
    }
}
