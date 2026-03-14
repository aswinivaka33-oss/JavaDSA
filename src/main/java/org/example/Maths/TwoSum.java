package org.example.Maths;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = new int[]{0,3,4,0,5};
        System.out.println(Arrays.toString(twoSum(nums, 0)));
    }
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hm = new HashMap<>();
        for (int i=0;i<nums.length;i++){
            hm.put(nums[i],i);
        }
        for (int i=0;i<nums.length;i++){
            if (target>=0){
                if (nums[i]<=target && (hm.get(target-nums[i])!=null && hm.get(target-nums[i])!=i)){
                    return new int[]{i,hm.get(target-nums[i])};
                }
            } else {
                if (nums[i]>=target && (hm.get(target-nums[i])!=null && hm.get(target-nums[i])!=i)){
                    return new int[]{i,hm.get(target-nums[i])};
                }
            }

        }
        return new int[]{-1,-1};
    }
}
