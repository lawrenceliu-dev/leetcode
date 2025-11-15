package com.leecode;

import java.util.Arrays;

class MedianTwoSortedArrays {
    public double solution(int[] nums1, int[] nums2) {
        int fullLength = (nums1.length + nums2.length)/2 + 1;
        int[] mergedArray = new int[fullLength];
        int i = 0;
        
        int j = 0;        
        for (int k = 0; k<fullLength; k++) {       
            boolean useNums1 = false;
            // boolean useNums2 = false;
            if ((i < nums1.length && j == nums2.length)) {
                 useNums1 = true;
            }
            if ((j < nums2.length && i < nums1.length) && (nums1[i] <= nums2[j])) {
                 useNums1 = true;
            }
            
            if (useNums1) {
                mergedArray[k] = nums1[i];                    
                i++;
            }
            else {
                mergedArray[k] = nums2[j];                    
                j++;
            }                                      
        }
        System.out.println("mergedArray: " + Arrays.toString(mergedArray));
        
        if ((nums1.length + nums2.length) % 2 == 1) {
            return mergedArray[fullLength - 1];
        }
        else {            
            double result = (mergedArray[fullLength - 2] +  mergedArray[fullLength - 1])/2.0;
            return result;
        }        
    }

    public static void main() {
        int[] nums1 = { 1, 2};
        int[] nums2 = { 3, 5};
        MedianTwoSortedArrays medianTwoSortedArrays = new MedianTwoSortedArrays();
        double result = medianTwoSortedArrays.solution(nums1, nums2);
        System.out.println(result);
    }
}