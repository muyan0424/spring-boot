package com.example.demo;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;

public class BubbleSortTest {

	@Test
	public void sortsUnsortedArray() {
		int[] arr = {5, 3, 8, 1, 2};
		BubbleSort.sort(arr);
		assertArrayEquals(new int[] {1, 2, 3, 5, 8}, arr);
	}

	@Test
	public void handlesEmptyArray() {
		int[] arr = {};
		BubbleSort.sort(arr);
		assertArrayEquals(new int[] {}, arr);
	}

	@Test
	public void handlesSingleElement() {
		int[] arr = {42};
		BubbleSort.sort(arr);
		assertArrayEquals(new int[] {42}, arr);
	}

	@Test
	public void keepsAlreadySortedArray() {
		int[] arr = {1, 2, 3, 4};
		BubbleSort.sort(arr);
		assertArrayEquals(new int[] {1, 2, 3, 4}, arr);
	}

	@Test
	public void sortsArrayWithDuplicates() {
		int[] arr = {3, 1, 3, 2, 1};
		BubbleSort.sort(arr);
		assertArrayEquals(new int[] {1, 1, 2, 3, 3}, arr);
	}

	@Test
	public void sortsNegativeNumbers() {
		int[] arr = {-2, 0, -5, 3};
		BubbleSort.sort(arr);
		assertArrayEquals(new int[] {-5, -2, 0, 3}, arr);
	}

	@Test
	public void sortsReversedArray() {
		int[] arr = {5, 4, 3, 2, 1};
		BubbleSort.sort(arr);
		assertArrayEquals(new int[] {1, 2, 3, 4, 5}, arr);
	}

}