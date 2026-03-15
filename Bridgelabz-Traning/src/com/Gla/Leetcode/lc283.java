package com.Gla.Leetcode;

import com.sun.jdi.PathSearchingVirtualMachine;

import java.util.Arrays;

public class Problem283 {
    public void movesZeroes(int[] nums) {
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] ! = 0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
        public static void main (String[] args){
            int[] arr = {0, 1, 0, 3, 12};
            Problem283 p = new Problem283();
            obj.moveZeroes(arr);
            System.out.println(Arrays.toString(arr));
        }
    }
}

