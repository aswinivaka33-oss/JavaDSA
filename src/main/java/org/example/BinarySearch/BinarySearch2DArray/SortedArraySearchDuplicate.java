package org.example.BinarySearch.BinarySearch2DArray;

public class SortedArraySearchDuplicate {
    class Solution {
        public int singleNonDuplicate(int[] nums) {
            int n=nums.length;int s=0;int e=n-1;
            if (n==1){
                return nums[0];
            }
            int mid=s+(e-s)/2;;
            while(s<=e){
                mid = s+(e-s)/2;
                if ((mid+1 < n && nums[mid]==nums[mid+1] && (e-mid+1)%2==0) || ((mid-s+1)%2!=0 && (e-mid+1)%2==0)){
                    e=mid-1;
                } else if ((mid-1>=0 && nums[mid]==nums[mid-1] && (mid-s+1)%2==0) || ((e-mid+1)%2!=0 && (mid-s+1)%2==0)){
                    s=mid+1;
                } else if (mid+1<n && nums[mid]!=nums[mid+1] && (mid-1>=0 && nums[mid]!=nums[mid-1])){
                    return nums[mid];
                }
            }
            return nums[s];
        }
    }
}
