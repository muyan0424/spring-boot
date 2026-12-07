package com.example.demo;

public final class BubbleSort {

	private BubbleSort() {
	}

	public static void sort(int[] arr) {
		for (int end = arr.length - 1; end > 0; end--) {
			boolean swapped = false;
			for (int i = 0; i < end; i++) {
				if (arr[i] > arr[i + 1]) {
					int tmp = arr[i];
					arr[i] = arr[i + 1];
					arr[i + 1] = tmp;
					swapped = true;
				}
			}
			if (!swapped) {
				return;
			}
		}
	}

}