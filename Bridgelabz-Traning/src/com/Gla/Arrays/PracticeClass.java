package com.Gla.Arrays;

import java.util.Arrays;

public class PracticeClass {
    public int[] linearSearch(int[] arr,int target)
    {
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return new int[]{i};
            }
        }
        return new int[]{-1};
    }




    public int[] twoSUm(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{i};
                }
            }
        }
        return new int[]{-1};

    }

    public static void main(String[] args) {



    }

}
