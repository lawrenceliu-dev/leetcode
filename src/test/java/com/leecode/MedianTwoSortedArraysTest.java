package com.leecode;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MedianTwoSortedArraysTest {
    
    private static final double DELTA = 0.0001;

    MedianTwoSortedArrays medianTwoSortedArrays = new MedianTwoSortedArrays();

    @Test
    public void testBasicCase() {        
        int[] nums1 = {1, 2};
        int[] nums2 = {3, 5};
        double result = medianTwoSortedArrays.solution(nums1, nums2);
        assertEquals(2.5, result, DELTA);
    }

    @Test
    public void testOddLength() {        
        int[] nums1 = {1, 3};
        int[] nums2 = {2};
        double result = medianTwoSortedArrays.solution(nums1, nums2);
        assertEquals(2.0, result, DELTA);
    }

    @Test
    public void testEvenLength() {
        
        int[] nums1 = {1, 2};
        int[] nums2 = {3, 4};
        double result = medianTwoSortedArrays.solution(nums1, nums2);
        assertEquals(2.5, result, DELTA);
    }

    @Test
    public void testNums1Empty() {        
        int[] nums1 = {};
        int[] nums2 = {1, 2, 3};
        double result = medianTwoSortedArrays.solution(nums1, nums2);
        assertEquals(2.0, result, DELTA);
    }

    @Test
    public void testNums2Empty() {        
        int[] nums1 = {1, 2, 3};
        int[] nums2 = {};
        double result = medianTwoSortedArrays.solution(nums1, nums2);
        assertEquals(2.0, result, DELTA);
    }    
}

