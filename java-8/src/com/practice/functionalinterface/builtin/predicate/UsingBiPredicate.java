package com.practice.functionalinterface.builtin.predicate;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;

public class UsingBiPredicate {
	
	public static void main(String[] args) {
		
		List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 0);
		List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 0);
		
		BiPredicate<List<Integer>, List<Integer>> customPredicate = (nums1, nums2) -> {
			if(nums1.size()!=nums2.size()) {
				return false;
			}
			
			for(int i=0; i < nums1.size(); i++) {
				if(!nums1.get(i).equals(nums2.get(i))) {
					return false;
				}
			}
			
			return true;
		};
		
		BiPredicate<List<Integer>, List<Integer>> inBuildPredicate = (nums1, nums2) -> nums1.equals(nums2);
		
		BiPredicate<List<Integer>, List<Integer>> shortPredicate = List::equals;
		
		System.out.println("List 1: " + numbers1);
		System.out.println("List 2: " + numbers2);
		System.out.println("\nCheck given lists are same?");
		System.out.println("Using custom: " + customPredicate.test(numbers1, numbers2));
		System.out.println("Using in build: " + inBuildPredicate.test(numbers1, numbers2));
		System.out.println("Using short: " + shortPredicate.test(numbers1, numbers2));
	}

}
