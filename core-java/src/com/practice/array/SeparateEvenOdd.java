package com.practice.array;

import java.util.Arrays;

public class SeparateEvenOdd {

	public static void main(String[] args) {
		
		int nums[] = new int[] {1,2,3,4,5,6,7,8,9,10};
		int output[] = new int[nums.length];
		
		int left=0;
		int right=nums.length-1;
		
		for(int i=0, j=right; i<nums.length; i++) {
			if((nums[i] % 2) == 0) {
				output[left++] = nums[i];
			}
			if((nums[j-i] % 2) == 1) {
				output[right--] = nums[j-i];
			}
		}
		
		System.out.println(Arrays.toString(output));

	}

}
